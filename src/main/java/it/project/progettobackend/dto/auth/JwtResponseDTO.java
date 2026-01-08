package it.project.progettobackend.dto.auth;

/**
 * Data Transfer Object for JWT authentication responses.
 * <p>
 * This record contains the JWT token and authenticated user information
 * returned after successful login. The token should be included in the
 * Authorization header of subsequent requests.
 * </p>
 *
 * @param token the JWT authentication token
 * @param id the unique identifier of the authenticated user
 * @param email the user's email address
 * @param firstName the user's first name
 * @param lastName the user's last name
 */
public record JwtResponseDTO(
        String token,
        Long id,
        String email,
        String firstName,
        String lastName
) {}