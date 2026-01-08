package it.project.progettobackend.security;

import it.project.progettobackend.model.AppUser;
import it.project.progettobackend.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JWT authentication filter for securing API endpoints.
 * <p>
 * This filter extends {@code OncePerRequestFilter} to ensure it executes once per request.
 * It intercepts incoming HTTP requests, extracts the JWT token from the Authorization header,
 * validates it, and sets the authentication context if the token is valid.
 * </p>
 * <p>
 * The filter looks for a Bearer token in the Authorization header. If found and valid,
 * it loads the user details and establishes the security context for the request.
 * </p>
 */
@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserRepository userRepository;

    /**
     * Filters incoming requests to authenticate users via JWT tokens.
     * <p>
     * This method extracts the JWT from the Authorization header, validates it,
     * retrieves the user details, and sets the Spring Security authentication context.
     * If any step fails, the request continues without authentication.
     * </p>
     *
     * @param request the HTTP request
     * @param response the HTTP response
     * @param filterChain the filter chain
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        try {

            String jwt = parseJwt(request);


            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {


                String email = jwtUtils.getUserNameFromJwtToken(jwt);


                AppUser userDetails = userRepository.findByEmail(email).orElse(null);

                if (userDetails != null) {

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities());

                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));


                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (Exception e) {

            logger.error("Impossibile impostare l'autenticazione utente: {}", e);
        }


        filterChain.doFilter(request, response);
    }


    /**
     * Extracts the JWT token from the Authorization header.
     * <p>
     * Looks for a header value starting with "Bearer " and returns the token part.
     * </p>
     *
     * @param request the HTTP request
     * @return the JWT token, or null if not found or invalid format
     */
    private String parseJwt(HttpServletRequest request) {
        String headerAuth = request.getHeader("Authorization");

        if (headerAuth != null && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7);
        }

        return null;
    }
}