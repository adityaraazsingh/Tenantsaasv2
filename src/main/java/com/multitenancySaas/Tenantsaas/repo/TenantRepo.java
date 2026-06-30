package com.multitenancySaas.Tenantsaas.repo;

import com.multitenancySaas.Tenantsaas.entity.TenantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TenantRepo extends JpaRepository<TenantEntity, Long> {
    Optional<TenantEntity> findByName(String name);
}