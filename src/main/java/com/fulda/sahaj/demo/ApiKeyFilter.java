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

/**
 * API Key Filter for protecting SaaS endpoints.
 * 
 * <p>This filter intercepts requests to protected endpoints (e.g., /saas/*)
 * and validates the presence and correctness of the X-API-KEY header.
 * Requests without a valid API key will receive a 401 Unauthorized response.
 * 
 * <p>The API key value is read from application.properties using @Value annotation.
 */
@Component
public class ApiKeyFilter extends GenericFilterBean {

    private static final String API_KEY_HEADER = "X-API-KEY";

    @Value("${api.key}")
    private String apiKey;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String path = httpRequest.getRequestURI();
        
        // Only protect /saas/* endpoints
        if (path.startsWith("/saas/")) {
            String requestApiKey = httpRequest.getHeader(API_KEY_HEADER);
            
            if (requestApiKey == null || !requestApiKey.equals(apiKey)) {
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write("{\"error\": \"Invalid or missing API Key\"}");
                return;
            }
        }
        
        chain.doFilter(request, response);
    }
}
