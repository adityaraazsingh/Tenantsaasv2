package com.multitenancySaas.Tenantsaas.tenant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class SchemaInitializer {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final String[] tenants = {"tenant1", "tenant2"};

    @PostConstruct
    public void init() {
        for (String tenant : tenants) {
            createTablesForTenant(tenant);
        }
    }

    private void createTablesForTenant(String tenant) {
        try {
            jdbcTemplate.execute("SET SCHEMA " + tenant);

            jdbcTemplate.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255)
                )
            """);

            System.out.println("✅ Tables created for: " + tenant);

        } catch (Exception e) {
            System.out.println("❌ Error for tenant: " + tenant);
            e.printStackTrace();
        }
    }
}