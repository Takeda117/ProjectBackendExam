package it.project.progettobackend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/**
 * Utility class for JWT token operations.
 * <p>
 * This class provides methods for generating, parsing, and validating JWT tokens
 * used for authentication in the application. It uses the JJWT library and
 * HMAC-SHA256 algorithm for token signing.
 * </p>
 * <p>
 * Configuration values (secret key and expiration time) are loaded from
 * application properties.
 * </p>
 */
@Component
public class JwtUtils {


    @Value("${jwt.secret}")
    private String jwtSecret;

    // Legge la durata (es. 86400000 ms = 24 ore)
    @Value("${jwt.expiration}")
    private int jwtExpirationMs;


    /**
     * Generates a JWT token for an authenticated user.
     * <p>
     * Creates a token with the user's email as the subject, current timestamp,
     * and expiration time based on configuration. The token is signed with
     * the application's secret key using HMAC-SHA256.
     * </p>
     *
     * @param authentication the Spring Security authentication object containing user details
     * @return the generated JWT token string
     */
    public String generateJwtToken(Authentication authentication) {
        UserDetails userPrincipal = (UserDetails) authentication.getPrincipal();

        return Jwts.builder()
                .setSubject(userPrincipal.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
                .signWith(key(), SignatureAlgorithm.HS256) // Firmiamo con la nostra chiave segreta
                .compact();
    }


    /**
     * Extracts the username (email) from a JWT token.
     * <p>
     * Parses the token and retrieves the subject claim, which contains
     * the user's email address.
     * </p>
     *
     * @param token the JWT token string
     * @return the username (email) from the token
     */
    public String getUserNameFromJwtToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key()).build()
                .parseClaimsJws(token).getBody().getSubject();
    }


    /**
     * Validates a JWT token.
     * <p>
     * Checks if the token is properly signed and not expired. Returns true
     * if valid, false otherwise. Logs specific error messages for different
     * validation failures.
     * </p>
     *
     * @param authToken the JWT token to validate
     * @return true if the token is valid, false otherwise
     */
    public boolean validateJwtToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(authToken);
            return true;
        } catch (SecurityException | MalformedJwtException e) {
            System.err.println("Invalid JWT signature: " + e.getMessage());
        } catch (ExpiredJwtException e) {
            System.err.println("JWT token is expired: " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.err.println("JWT token is unsupported: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("JWT claims string is empty: " + e.getMessage());
        }
        return false;
    }


    /**
     * Creates the signing key from the JWT secret.
     * <p>
     * Converts the secret string to bytes using UTF-8 encoding and creates
     * an HMAC key for token signing and validation.
     * </p>
     *
     * @return the signing key
     */
    private Key key() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }
}
