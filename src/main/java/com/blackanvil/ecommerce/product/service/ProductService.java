package com.blackanvil.ecommerce.product.service;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.exception.AccessDeniedException;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.product.dto.ProductCatalogResponse;
import com.blackanvil.ecommerce.product.dto.ProductCreateRequest;
import com.blackanvil.ecommerce.product.dto.ProductOptionResponse;
import com.blackanvil.ecommerce.product.dto.ProductResponse;
import com.blackanvil.ecommerce.product.dto.ProductUpdateRequest;
import com.blackanvil.ecommerce.product.event.ProductInactivatedEvent;
import com.blackanvil.ecommerce.product.exception.InvalidProductCatalogSortException;
import com.blackanvil.ecommerce.product.exception.ProductNoLongerAvailableException;
import com.blackanvil.ecommerce.product.exception.ProductAlreadyExistsException;
import com.blackanvil.ecommerce.product.exception.ProductNotFoundException;
import com.blackanvil.ecommerce.product.event.ProductDeletedEvent;
import com.blackanvil.ecommerce.product.model.Product;
import com.blackanvil.ecommerce.product.model.Category;
import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.product.mapper.ProductMapper;
import com.blackanvil.ecommerce.product.repository.IProductRepository;
import com.blackanvil.ecommerce.user.model.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private static final Map<String, String> CATALOG_SORT_COLUMNS = Map.of(
            "id", "product_id",
            "category", "product_category",
            "targetGender", "target_gender",
            "name", "product_name",
            "shortDesc", "short_desc",
            "minPrice", "min_price",
            "sizeCount", "size_count",
            "colorCount", "color_count"
    );

    private final IProductRepository    iProductRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final ProductMapper productMapper;

    @Transactional
    public ProductResponse createProduct(ProductCreateRequest request) {
        String productName = request.name().trim();
        if (iProductRepository.existsByProductNameIgnoreCase(productName))
            throw new ProductAlreadyExistsException("{ name: %s }".formatted(productName));

        Product product = Product.builder()
                .productCategory(Category.CALZADO)
                .targetGender(request.targetGender())
                .productName(productName)
                .productShortDesc(request.shortDesc())
                .productLongDesc(request.longDesc())
                .build();

        Product saved = this.iProductRepository.save(product);

        log.info("Producto creado exitosamente { ID: {}, categoría: {}, nombre: {} }", saved.getProductId(), saved.getProductCategory(), saved.getProductName());

        return this.productMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<ProductCatalogResponse> getAllPublicProducts(TargetGender targetGender, Pageable pageable) {
        Pageable catalogPageable = toCatalogPageable(pageable);
        return this.iProductRepository.findPublicCatalog(targetGender.name(), catalogPageable)
                .map(this.productMapper::toCatalogResponse);
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> getAllAdminProducts(
            TargetGender targetGender,
            RowStatus rowStatus,
            String search,
            Pageable pageable
    ) {
        String normalizedSearch = search == null || search.isBlank()
                ? "%%"
                : "%%%s%%".formatted(search.trim());
        Pageable unsortedPageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize());

        return this.iProductRepository.searchAdminProducts(
                targetGender != null,
                targetGender,
                rowStatus != null,
                rowStatus,
                normalizedSearch,
                RowStatus.ACTIVE,
                unsortedPageable
        )
                .map(this.productMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<ProductOptionResponse> getProductOptions() {
        return this.iProductRepository.findAllOptionsForSelect(RowStatus.ACTIVE).stream()
                .map(this.productMapper::toOptionResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getPublicProductById(UUID id) {
        Product p = this.findProductByIdOrThrow(id);

        if (p.getRowStatus() != RowStatus.ACTIVE) 
            throw new ProductNoLongerAvailableException("{ ID: %s }".formatted(id));

        return this.productMapper.toResponse(p);
    }

    @Transactional(readOnly = true)
    public ProductResponse getAdminProductById(UUID id) {
        return this.productMapper.toResponse(this.findProductByIdOrThrow(id));
    }

    @Transactional
    public ProductResponse updateProduct(UUID id, ProductUpdateRequest request) {
        Product product = this.findProductByIdOrThrow(id);

        String productName = request.name().trim();
        if (iProductRepository.existsByProductNameIgnoreCaseAndProductIdNot(productName, id))
            throw new ProductAlreadyExistsException("{ name: %s }".formatted(productName));

        product.setProductName(productName);
        product.setTargetGender(request.targetGender());
        product.setProductShortDesc(request.shortDesc());
        product.setProductLongDesc(request.longDesc());

        log.info("Producto modificado exitosamente { ID: {} }", product.getProductId());

        return this.productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse updateProductStatus(
            UUID id,
            StatusUpdateRequest request,
            AuthenticatedUserPrincipal actor
    ) {
        if (request.rowStatus() == RowStatus.DELETED
                && actor.role() != UserRole.ADMIN) {
            throw new AccessDeniedException("Solo un administrador puede eliminar registros de forma lógica.");
        }

        Product product = this.findProductByIdOrThrow(id);
        RowStatus lastStatus = product.getRowStatus();
        product.setRowStatus(request.rowStatus());
        // Guardamos el cambio de estado antes de publicar los eventos
        product = this.iProductRepository.saveAndFlush(product); 

        if (lastStatus != request.rowStatus()) {
            if (request.rowStatus() == RowStatus.INACTIVE && lastStatus == RowStatus.ACTIVE)
                this.eventPublisher.publishEvent(new ProductInactivatedEvent(id));

            if (request.rowStatus() == RowStatus.DELETED)
                this.eventPublisher.publishEvent(new ProductDeletedEvent(id));
        }

        log.info("Estado del Producto modificado exitosamente { ID: {}, Estado Anterior: {}, Nuevo Estado: {} }", product.getProductId(), lastStatus, product.getRowStatus());

        return this.productMapper.toResponse(product);
    }

    private Pageable toCatalogPageable(Pageable pageable) {
        Sort sort = pageable.getSort().isUnsorted()
                ? Sort.by("product_name").ascending().and(Sort.by("product_id").ascending())
                : Sort.by(
                    pageable.getSort().stream()
                            .map(order -> {
                                String column = CATALOG_SORT_COLUMNS.get(order.getProperty());
                                if (column == null)
                                    throw new InvalidProductCatalogSortException(order.getProperty());
                                return order.withProperty(column);
                            })
                            .toList()
                );

        if (sort.getOrderFor("product_id") == null)
            sort = sort.and(Sort.by("product_id").ascending());

        return PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
    }

    public Product findProductByIdOrThrow(UUID id) {
        return iProductRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("{ ID: %s }".formatted(id)));
    }
}