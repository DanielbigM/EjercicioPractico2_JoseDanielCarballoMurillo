package com.medicare.app.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String roleName = authority.getAuthority();
            if (roleName.equals("ROLE_ADMIN")) {
                response.sendRedirect("/usuarios");
                return;
            } else if (roleName.equals("ROLE_MEDICO") || roleName.equals("ROLE_PACIENTE")) {
                response.sendRedirect("/citas");
                return;
            }
        }
        response.sendRedirect("/");
    }
}
