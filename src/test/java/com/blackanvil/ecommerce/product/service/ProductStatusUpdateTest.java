package com.blackanvil.ecommerce.product.service;

import tools.jackson.databind.ObjectMapper;
import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.product.event.ProductDeletedEvent;
import com.blackanvil.ecommerce.product.event.ProductInactivatedEvent;
import com.blackanvil.ecommerce.product.model.Category;
import com.blackanvil.ecommerce.product.model.Product;
import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.product.mapper.ProductMapper;
import com.blackanvil.ecommerce.product.repository.IProductRepository;
import com.blackanvil.ecommerce.user.model.UserRole;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

class ProductStatusUpdateTest {

    private final IProductRepository repository = mock(IProductRepository.class);
    private final ApplicationEventPublisher eventPublisher = mock(ApplicationEventPublisher.class);
    private final ProductService service = new ProductService(
            repository,
            eventPublisher,
            new ProductMapper(new ObjectMapper())
    );
    private final AuthenticatedUserPrincipal admin =
            new AuthenticatedUserPrincipal(UUID.randomUUID(), "admin@example.com", UserRole.ADMIN);

    @Test
    void inactivationIsFlushedBeforePublishingItsEvent() {
        assertStatusIsFlushedBeforeEvent(RowStatus.INACTIVE, new ProductInactivatedEvent(productId));
    }

    @Test
    void deletionIsFlushedBeforePublishingItsEvent() {
        assertStatusIsFlushedBeforeEvent(RowStatus.DELETED, new ProductDeletedEvent(productId));
    }

    private final UUID productId = UUID.randomUUID();

    private void assertStatusIsFlushedBeforeEvent(RowStatus status, Object event) {
        Product product = spy(Product.builder()
                .productId(productId)
                .productCategory(Category.CALZADO)
                .targetGender(TargetGender.UNISEX)
                .productName("Producto")
                .productShortDesc("Descripción corta")
                .productLongDesc("Descripción")
                .rowStatus(RowStatus.ACTIVE)
                .build());
        when(repository.findById(productId)).thenReturn(Optional.of(product));
        when(repository.saveAndFlush(product)).thenReturn(product);

        var response = service.updateProductStatus(productId, new StatusUpdateRequest(status), admin);

        var order = inOrder(product, repository, eventPublisher);
        order.verify(product).setRowStatus(status);
        order.verify(repository).saveAndFlush(product);
        order.verify(eventPublisher).publishEvent(event);
        assertEquals(status, response.status());
    }
}
