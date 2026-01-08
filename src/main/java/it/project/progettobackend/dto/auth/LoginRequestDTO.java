package it.project.progettobackend.dto.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for user login requests.
 * <p>
 * This record contains the credentials required for user authentication.
 * Both fields are validated to ensure they are not blank.
 * </p>
 *
 * @param email the user's email address (required, non-blank)
 * @param password the user's password (required, non-blank)
 */
public record LoginRequestDTO(
        @NotBlank(message = "L'email è obbligatoria")
        String email,

        @NotBlank(message = "La password è obbligatoria")
        String password
) {}
