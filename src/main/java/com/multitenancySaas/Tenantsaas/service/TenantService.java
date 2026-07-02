package com.multitenancySaas.Tenantsaas.service;

import com.multitenancySaas.Tenantsaas.entity.TenantEntity;
import com.multitenancySaas.Tenantsaas.repo.TenantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TenantService {

    @Autowired
    private TenantRepo tenantRepo;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTenant(String tenantName) {

        // 0. Check if already exists
        if (tenantRepo.findByName(tenantName).isPresent()) {
            throw new RuntimeException("Tenant already exists");
        }

        // 1. Create schema (always safe)
        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS " + tenantName);

        // 2. Create tables explicitly inside schema (NO SET SCHEMA)
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS %s.users (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255)
            )
        """.formatted(tenantName));

        // 3. Save in public.tenants
        TenantEntity tenant = new TenantEntity();
        tenant.setName(tenantName);
        tenant.setCreatedAt(LocalDateTime.now());
        tenantRepo.save(tenant);

        System.out.println("🔥 Tenant ready: " + tenantName);
    }
}