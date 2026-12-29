package com.blackanvil.ecommerce.shipping.repository;

import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.shipping.model.ShippingMethod;
import com.blackanvil.ecommerce.shipping.model.ShippingZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IShippingZoneRepository extends JpaRepository<ShippingZone, Long> {

    Optional<ShippingZone> findFirstByShippingMethodAndRowStatus(
            ShippingMethod method,
            RowStatus status
    );

    List<ShippingZone> findAllByRowStatusOrderByBaseCostAsc(RowStatus status);

    List<ShippingZone> findAllByRowStatusNotOrderByBaseCostAsc(RowStatus status);

    @Query(value = """
        SELECT * FROM shipping_zone
        WHERE row_status = 'ACTIVE'
          AND postal_codes @> CAST(:postalCodeJson AS jsonb)
        ORDER BY shipping_zone_id ASC
        LIMIT 1
    """, nativeQuery = true)
    Optional<ShippingZone> findActiveZoneByPostalCode(@Param("postalCodeJson") String postalCodeJson);
}
