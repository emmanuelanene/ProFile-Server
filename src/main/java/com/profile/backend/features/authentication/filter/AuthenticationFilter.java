package com.profile.backend.features.authentication.filter;

import com.profile.backend.features.authentication.model.AuthenticationUser;
import com.profile.backend.features.authentication.service.AuthenticationService;
import com.profile.backend.features.authentication.utils.JsonWebToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class AuthenticationFilter extends HttpFilter {

    private final List<String> unsecuredEndpoints = Arrays.asList(
        "/api/v1/authentication/login",
        "/api/v1/authentication/register",
        "/api/v1/authentication/reset-password",
        "/api/v1/authentication/send-password-rest-token"
    );

    private final AuthenticationService authenticationService;
    private final JsonWebToken jsonWebTokenService;

    public AuthenticationFilter(AuthenticationService authenticationService, JsonWebToken jsonWebTokenService) {
        this.authenticationService = authenticationService;
        this.jsonWebTokenService = jsonWebTokenService;
    }

    @Override
    public void doFilter(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        response.addHeader("Access-Control-Allow-Origin", "*");
        response.addHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.addHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");


        if("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }


        String path = request.getRequestURI();

        if (unsecuredEndpoints.contains(path)) {
            chain.doFilter(request, response);
            return;
        }

        try {
            String authorization = request.getHeader("Authorization");

            if (authorization == null && !authorization.startsWith("Bearer ")) {
                throw new ServletException("Invalid token");
            }

            String token = authorization.substring(7);

            boolean validateToken = jsonWebTokenService.isTokenExpired(token);

            if (validateToken) {
                throw new ServletException("Invalid/Expired token");
            }

            String user = jsonWebTokenService.getEmailFromToken(token);

            // WORK ON THIS IMMEDIATELY IN "AuthenticationService"
            AuthenticationUser authenticationUser = AuthenticationService.getUser(user);

            request.setAttribute("user", authenticationUser);
            chain.doFilter(request, response);
        }

        catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"message\" : \"Invalid authorization token, or token missing.\"}");
        }



        super.doFilter(request, response, chain);
    }
}
