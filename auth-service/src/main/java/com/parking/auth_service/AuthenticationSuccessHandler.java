package com.parking.auth_service;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import java.io.IOException;

public class AuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws ServletException, IOException {
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN")); // Check user role
        String redirectUrl = isAdmin ? "/api/v1/view/admin" : "/api/v1/view/user";

        // Log session ID for debugging
        System.out.println("Session ID: " + request.getSession().getId());

        response.setStatus(HttpServletResponse.SC_FOUND); // Set HTTP status for redirection
        response.sendRedirect(redirectUrl);
    }
}
