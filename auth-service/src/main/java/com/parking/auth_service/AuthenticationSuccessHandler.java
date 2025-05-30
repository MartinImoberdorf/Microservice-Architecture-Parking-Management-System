package com.parking.auth_service;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.core.context.SecurityContextHolder;
import java.io.IOException;

public class AuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws ServletException, IOException {
        SecurityContextHolder.getContext().setAuthentication(authentication);

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN")); // Check user role

        // Use the gateway's base URL for redirection
        String gatewayBaseUrl = "http://localhost:8080";
        String redirectUrl = isAdmin ? gatewayBaseUrl + "/api/v1/view/admin" : gatewayBaseUrl + "/api/v1/view/user";

        // Log session ID for debugging
        System.out.println("Session ID: " + request.getSession().getId());
        System.out.println("SecurityContext: " + SecurityContextHolder.getContext().getAuthentication());

        response.setStatus(HttpServletResponse.SC_FOUND); // Set HTTP status for redirection
        response.sendRedirect(redirectUrl); // Redirect to the appropriate view
    }
}
