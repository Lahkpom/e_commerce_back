package com.proyecto.proyecto_techlab_springboot.image.storage;

import com.proyecto.proyecto_techlab_springboot.image.exception.StorageOperationException;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.Delete;
import software.amazon.awssdk.services.s3.model.DeleteObjectsRequest;
import software.amazon.awssdk.services.s3.model.ObjectIdentifier;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.net.URI;
import java.time.Duration;
import java.util.List;

@Slf4j
@Component
public class R2StorageService {

    private static final int DELETE_BATCH_SIZE = 1000;

    private final S3Client s3Client;
    private final S3Presigner s3Presigner;
    private final String publicBucket;
    private final String privateBucket;
    private final String publicBaseUrl;

    public R2StorageService(
            @Value("${r2.endpoint}") String endpoint,
            @Value("${r2.region:auto}") String region,
            @Value("${r2.access-key-id}") String accessKeyId,
            @Value("${r2.secret-access-key}") String secretAccessKey,
            @Value("${r2.public-bucket}") String publicBucket,
            @Value("${r2.private-bucket}") String privateBucket,
            @Value("${r2.public-base-url}") String publicBaseUrl
    ) {
        StaticCredentialsProvider credentials = StaticCredentialsProvider.create(
                AwsBasicCredentials.create(accessKeyId, secretAccessKey)
        );
        URI endpointUri = URI.create(endpoint);
        Region awsRegion = Region.of(region);
        S3Configuration s3Configuration = S3Configuration.builder()
                .pathStyleAccessEnabled(true)
                .build();

        this.s3Client = S3Client.builder()
                .endpointOverride(endpointUri)
                .region(awsRegion)
                .credentialsProvider(credentials)
                .serviceConfiguration(s3Configuration)
                .build();
        this.s3Presigner = S3Presigner.builder()
                .endpointOverride(endpointUri)
                .region(awsRegion)
                .credentialsProvider(credentials)
                .serviceConfiguration(s3Configuration)
                .build();
        this.publicBucket = publicBucket;
        this.privateBucket = privateBucket;
        this.publicBaseUrl = publicBaseUrl.replaceAll("/+$", "");
    }

    public String createSignedUploadUrl(String objectKey, String contentType) {
        try {
            return this.s3Presigner.presignPutObject(PutObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofMinutes(10))
                    .putObjectRequest(PutObjectRequest.builder()
                            .bucket(this.publicBucket)
                            .key(objectKey)
                            .contentType(contentType)
                            .build())
                    .build())
                    .url()
                    .toString();
        } catch (SdkException ex) {
            throw new StorageOperationException("No se pudo generar la URL firmada de Cloudflare R2.", ex);
        }
    }

    public String buildPublicUrl(String objectKey) {
        String[] segments = objectKey.split("/");
        return UriComponentsBuilder.fromUriString(this.publicBaseUrl)
                .pathSegment(segments)
                .build()
                .encode()
                .toUriString();
    }

    public void uploadPrivateObject(String objectKey, byte[] contents, String contentType) {
        try {
            this.s3Client.putObject(
                    PutObjectRequest.builder()
                            .bucket(this.privateBucket)
                            .key(objectKey)
                            .contentType(contentType)
                            .build(),
                    RequestBody.fromBytes(contents)
            );
        } catch (SdkException ex) {
            throw new StorageOperationException("No se pudo guardar el archivo en el bucket privado de Cloudflare R2.", ex);
        }
    }

    public void deleteFiles(List<String> objectKeys) {
        for (int start = 0; start < objectKeys.size(); start += DELETE_BATCH_SIZE) {
            List<ObjectIdentifier> objects = objectKeys.subList(
                            start,
                            Math.min(start + DELETE_BATCH_SIZE, objectKeys.size())
                    )
                    .stream()
                    .map(key -> ObjectIdentifier.builder().key(key).build())
                    .toList();

            try {
                var response = this.s3Client.deleteObjects(DeleteObjectsRequest.builder()
                        .bucket(this.publicBucket)
                        .delete(Delete.builder().objects(objects).build())
                        .build());
                if (!response.errors().isEmpty())
                    throw new StorageOperationException("Cloudflare R2 no pudo eliminar uno o más archivos.");
            } catch (SdkException ex) {
                throw new StorageOperationException("No se pudieron eliminar archivos de Cloudflare R2.", ex);
            }
        }
        if (!objectKeys.isEmpty())
            log.info("Se eliminaron {} archivo(s) del bucket público de Cloudflare R2", objectKeys.size());
    }

    public String extractPathFromPublicUrl(String publicUrl) {
        String prefix = this.publicBaseUrl + "/";
        if (!publicUrl.startsWith(prefix))
            throw new StorageOperationException("La URL de imagen no pertenece al bucket público configurado.");

        return publicUrl.substring(prefix.length());
    }

    @PreDestroy
    public void close() {
        this.s3Presigner.close();
        this.s3Client.close();
    }
}
