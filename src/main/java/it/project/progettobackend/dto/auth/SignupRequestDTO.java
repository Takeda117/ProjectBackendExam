package it.project.progettobackend.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object for user registration requests.
 * <p>
 * This record contains the essential information required to create a new user account.
 * All fields are validated with Jakarta Bean Validation annotations.
 * </p>
 *
 * @param email the user's email address (required, must be valid email format)
 * @param password the user's password (required, minimum 6 characters)
 * @param firstName the user's first name (required, non-blank)
 * @param lastName the user's last name (required, non-blank)
 */
public record SignupRequestDTO(
        @NotBlank @Email(message = "Email non valida")
        String email,

        @NotBlank @Size(min = 6, message = "La password deve avere almeno 6 caratteri")
        String password,

        @NotBlank
        String firstName,

        @NotBlank
        String lastName
) {}