package com.proyecto.proyecto_techlab_springboot.model;

import com.proyecto.proyecto_techlab_springboot.fiscal.model.FiscalReceipt;
import com.proyecto.proyecto_techlab_springboot.product.model.Product;
import com.proyecto.proyecto_techlab_springboot.sale.model.Sale;
import com.proyecto.proyecto_techlab_springboot.salereturn.model.SaleReturn;
import com.proyecto.proyecto_techlab_springboot.user.model.Users;
import org.hibernate.annotations.UuidGenerator;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UuidV7DomainIdentifiersTest {

    @Test
    void domainPrimaryKeysDeclareVersion7Generation() throws NoSuchFieldException {
        assertVersion7(Users.class, "userId");
        assertVersion7(Product.class, "productId");
        assertVersion7(Sale.class, "saleId");
        assertVersion7(SaleReturn.class, "returnId");
        assertVersion7(FiscalReceipt.class, "fiscalReceiptId");
    }

    private void assertVersion7(Class<?> entityType, String fieldName) throws NoSuchFieldException {
        Field idField = entityType.getDeclaredField(fieldName);
        UuidGenerator generator = idField.getAnnotation(UuidGenerator.class);

        assertNotNull(generator, () -> entityType.getSimpleName() + "." + fieldName + " must declare @UuidGenerator");
        assertEquals(UuidGenerator.Style.VERSION_7, generator.style());
    }
}
