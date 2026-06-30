package com.multitenancySaas.Tenantsaas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class TenantService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTenant(String tenantName) {

        // 1. Create schema
        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS " + tenantName);

        // 2. Switch schema
        jdbcTemplate.execute("SET SCHEMA " + tenantName);

        // 3. Create tables
        jdbcTemplate.execute("""
            CREATE TABLE IF NOT EXISTS users (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255)
            )
        """);

        System.out.println("🔥 Tenant ready: " + tenantName);
    }
}