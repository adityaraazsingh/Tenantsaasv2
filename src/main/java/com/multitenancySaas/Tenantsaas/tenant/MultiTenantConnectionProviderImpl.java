package com.multitenancySaas.Tenantsaas.tenant;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import org.springframework.stereotype.Component;
import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;

@Component
public class MultiTenantConnectionProviderImpl
        implements MultiTenantConnectionProvider<Object> {

    private final DataSource dataSource;

    public MultiTenantConnectionProviderImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Connection getAnyConnection() throws SQLException {
        System.out.println("🚨 getAnyConnection()");
        return dataSource.getConnection();
    }

    @Override
    public Connection getConnection(Object tenantIdentifier) throws SQLException {
        Connection connection = dataSource.getConnection();

        String schema = (tenantIdentifier != null)
                ? tenantIdentifier.toString()
                : "public";

        connection.createStatement().execute("SET SCHEMA " + schema);

        System.out.println("🔥 SWITCHING TO SCHEMA: " + schema);
        return connection;
    }

    @Override
    public void releaseConnection(Object tenantIdentifier, Connection connection) throws SQLException {
        try {
            connection.createStatement().execute("SET SCHEMA public");
        } catch (Exception ignored) {}
        connection.close();
    }

    @Override public void releaseAnyConnection(Connection connection) throws SQLException { connection.close(); }
    @Override public boolean supportsAggressiveRelease() { return false; }
    @Override public boolean isUnwrappableAs(Class unwrapType) { return false; }
    @Override public <T> T unwrap(Class<T> unwrapType) { return null; }
}