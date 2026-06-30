package com.multitenancySaas.Tenantsaas.tenant;

import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
public class MultiTenantConnectionProviderImpl
        implements org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider<Object> {

    private static DataSource staticDataSource;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        MultiTenantConnectionProviderImpl.staticDataSource = dataSource;
    }

    private DataSource getDataSource() {
        return staticDataSource;
    }

    @Override
    public Connection getAnyConnection() throws SQLException {
        System.out.println("🚨 getAnyConnection()");
        return getDataSource().getConnection();
    }

    @Override
    public Connection getConnection(Object tenantIdentifier) throws SQLException {
        Connection connection = getDataSource().getConnection();

        String schema = (tenantIdentifier != null)
                ? tenantIdentifier.toString()
                : "public";

        try (var stmt = connection.createStatement()) {
            stmt.execute("SET SCHEMA " + schema);
        }

        System.out.println("🔥 SET SCHEMA " + schema);

        return connection;
    }

    @Override
    public void releaseConnection(Object tenantIdentifier, Connection connection) throws SQLException {
        try (var stmt = connection.createStatement()) {
            stmt.execute("SET SCHEMA public");
        } catch (Exception ignored) {}
        connection.close();
    }

    @Override public void releaseAnyConnection(Connection connection) throws SQLException { connection.close(); }
    @Override public boolean supportsAggressiveRelease() { return false; }
    @Override public boolean isUnwrappableAs(Class unwrapType) { return false; }
    @Override public <T> T unwrap(Class<T> unwrapType) { return null; }
}