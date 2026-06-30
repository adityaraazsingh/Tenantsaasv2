package com.multitenancySaas.Tenantsaas.config;

import com.multitenancySaas.Tenantsaas.tenant.MultiTenantConnectionProviderImpl;
import com.multitenancySaas.Tenantsaas.tenant.TenantResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;
import javax.sql.DataSource;

@Configuration
public class HibernateConfig {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private MultiTenantConnectionProviderImpl connectionProvider;

    @Autowired
    private TenantResolver tenantResolver;

    @PostConstruct
    public void setup() {
        connectionProvider.setDataSource(dataSource);
    }
}