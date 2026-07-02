package com.multitenancySaas.Tenantsaas.config;

import org.springframework.context.annotation.Configuration;
import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;

import java.util.Map;

@Configuration
public class HibernateConfig implements HibernatePropertiesCustomizer {

    private final MultiTenantConnectionProvider provider;
    private final CurrentTenantIdentifierResolver resolver;

    public HibernateConfig(MultiTenantConnectionProvider provider,
                           CurrentTenantIdentifierResolver resolver) {
        this.provider = provider;
        this.resolver = resolver;
    }

    @Override
    public void customize(Map<String, Object> props) {
        props.put("hibernate.multi_tenant_connection_provider", provider);
        props.put("hibernate.tenant_identifier_resolver", resolver);
        props.put("hibernate.multiTenancy", "SCHEMA");

        System.out.println("🔥 MultiTenant wired via Spring");
    }
}

