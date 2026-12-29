package com.blackanvil.ecommerce.user.repository;

import com.blackanvil.ecommerce.user.model.Users;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.user.model.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IUserRepository extends JpaRepository<Users, UUID> {
    Optional<Users> findByUserEmailIgnoreCase(String email);

    @Query("""
            SELECT u
            FROM Users u
            WHERE u.userRole IN :allowedRoles
              AND (:filterRole = false OR u.userRole = :roleFilter)
              AND (:filterRowStatus = false OR u.rowStatus = :rowStatus)
              AND (LOWER(u.userName) LIKE LOWER(:searchPattern)
                   OR LOWER(u.userEmail) LIKE LOWER(:searchPattern)
                   OR LOWER(COALESCE(u.companyName, '')) LIKE LOWER(:searchPattern)
                   OR LOWER(COALESCE(u.taxIdNumber, '')) LIKE LOWER(:searchPattern))
            ORDER BY u.userName ASC
            """)
    Page<Users> searchUsersAdmin(
            @Param("allowedRoles") List<UserRole> allowedRoles,
            @Param("filterRole") boolean filterRole,
            @Param("roleFilter") UserRole roleFilter,
            @Param("filterRowStatus") boolean filterRowStatus,
            @Param("rowStatus") RowStatus rowStatus,
            @Param("searchPattern") String searchPattern,
            Pageable pageable
    );
}
