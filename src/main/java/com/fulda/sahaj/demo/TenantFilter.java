package com.fulda.sahaj.demo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Tenant Filter for multi-tenant SaaS architecture.
 * 
 * <p>This filter intercepts requests to protected endpoints (e.g., /saas/*)
 * and validates the presence and correctness of the X-TENANT-ID header.
 * Requests without a valid tenant ID will receive a 401 Unauthorized response.
 * 
 * <p>The allowed tenant IDs are read from application.properties as a 
 * comma-separated string and parsed into a list for validation.
 * 
 * <p>This filter works alongside the ApiKeyFilter to provide multi-layered
 * security for SaaS endpoints.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Component
public class TenantFilter extends GenericFilterBean {

    private static final String TENANT_ID_HEADER = "X-TENANT-ID";

    @Value("${allowed.tenants}")
    private String allowedTenantsConfig;

    /**
     * Parses the comma-separated tenant configuration string into a list.
     * 
     * @return List of allowed tenant IDs
     */
    private List<String> getAllowedTenants() {
        return Arrays.asList(allowedTenantsConfig.split(","))
                .stream()
                .map(String::trim)
                .toList();
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String path = httpRequest.getRequestURI();
        
        // Only protect /saas/* endpoints
        if (path.startsWith("/saas/")) {
            String tenantId = httpRequest.getHeader(TENANT_ID_HEADER);
            List<String> allowedTenants = getAllowedTenants();
            
            if (tenantId == null || tenantId.isBlank()) {
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write("{\"error\": \"Missing Tenant ID\"}");
                return;
            }
            
            if (!allowedTenants.contains(tenantId)) {
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write("{\"error\": \"Invalid Tenant ID: " + tenantId + "\"}");
                return;
            }
        }
        
        chain.doFilter(request, response);
    }
}
