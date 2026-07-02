package com.multitenancySaas.Tenantsaas.tenant;

import com.multitenancySaas.Tenantsaas.repo.TenantRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TenantFilter extends OncePerRequestFilter {

    // Gatekeeper 🛂
    //- checks passport (tenant)
    //- allows valid users
    //- rejects politely
    //- doesn’t block staff (public endpoints)

    @Autowired
    private TenantRepo tenantRepo;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // 🟢 Skip tenant check for public endpoints
        if (path.startsWith("/tenants") || path.startsWith("/h2-console")) {
            filterChain.doFilter(request, response);
            return;
        }

        String tenant = request.getHeader("X-Tenant-ID");

        if (tenant == null || tenant.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Missing X-Tenant-ID header");
            return;
        }

        if (tenantRepo.findByName(tenant).isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("Invalid tenant");
            return;
        }

        try {
            TenantContext.setTenant(tenant);
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear(); // 🔥 VERY IMPORTANT
        }
    }
}