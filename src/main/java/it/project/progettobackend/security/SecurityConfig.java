package it.project.progettobackend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

/**
 * Spring Security configuration for the application.
 * <p>
 * This class configures the security settings including:
 * <ul>
 *   <li>Password encoding using BCrypt</li>
 *   <li>JWT-based stateless authentication</li>
 *   <li>Authorization rules for different endpoints and roles</li>
 *   <li>CORS configuration for cross-origin requests</li>
 *   <li>Custom authentication filter integration</li>
 * </ul>
 * </p>
 * <p>
 * The application uses JWT tokens for authentication instead of sessions,
 * making it suitable for RESTful APIs and stateless client applications.
 * </p>
 */
@Configuration
public class SecurityConfig {

    private final AuthTokenFilter authTokenFilter;

    /**
     * Constructs the SecurityConfig with required dependencies.
     *
     * @param authTokenFilter the JWT authentication filter
     */
    public SecurityConfig(AuthTokenFilter authTokenFilter) {
        this.authTokenFilter = authTokenFilter;
    }


    /**
     * Creates a password encoder bean using BCrypt.
     * <p>
     * BCrypt is a strong hashing function designed for password storage.
     * It automatically handles salting and is resistant to brute-force attacks.
     * </p>
     *
     * @return the BCrypt password encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    /**
     * Creates the authentication manager bean.
     * <p>
     * The authentication manager is responsible for processing authentication
     * requests using the configured authentication providers.
     * </p>
     *
     * @param authConfig the authentication configuration
     * @return the authentication manager
     * @throws Exception if configuration fails
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }


    /**
     * Creates a DAO authentication provider bean.
     * <p>
     * Configures the authentication provider to use the UserDetailsService
     * for loading user data and BCrypt for password verification.
     * </p>
     *
     * @param userDetailsService the service for loading user details
     * @return the configured authentication provider
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService) {


        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);


        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }


    /**
     * Configures the security filter chain with authorization rules.
     * <p>
     * Sets up:
     * <ul>
     *   <li>CORS configuration</li>
     *   <li>CSRF disabled (not needed for JWT-based auth)</li>
     *   <li>Stateless session management</li>
     *   <li>Endpoint authorization rules based on roles</li>
     *   <li>JWT authentication filter</li>
     * </ul>
     * </p>
     * <p>
     * Public endpoints include /api/auth/** for login/signup.
     * Some endpoints require specific roles (e.g., ADMIN for GET /api/characters).
     * </p>
     *
     * @param http the HttpSecurity configuration object
     * @param daoAuthenticationProvider the authentication provider
     * @return the configured security filter chain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, DaoAuthenticationProvider daoAuthenticationProvider) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/saluto").permitAll()
                        // REGOLE RUOLI
                        .requestMatchers(HttpMethod.GET, "/api/characters").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/campaigns").hasAnyRole("DM", "ADMIN")
                        .anyRequest().authenticated()
                );

        http.authenticationProvider(daoAuthenticationProvider);
        http.addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    /**
     * Configures CORS settings for cross-origin requests.
     * <p>
     * Allows requests from specified origins (localhost ports for development)
     * with common HTTP methods and headers. Credentials are allowed to support
     * cookies and authorization headers.
     * </p>
     *
     * @return the CORS configuration source
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:4200", "http://localhost:3000", "http://localhost:8080"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}