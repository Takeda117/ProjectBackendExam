package it.project.progettobackend.controller;

import it.project.progettobackend.model.AppUser;
import it.project.progettobackend.model.Role;
import it.project.progettobackend.repository.UserRepository;
import it.project.progettobackend.service.ImageService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for managing user profiles and user-related operations.
 * <p>
 * This controller handles HTTP requests related to users, including:
 * <ul>
 *   <li>Searching users by role, gender, country, or birth date</li>
 *   <li>Updating the authenticated user's profile information and image</li>
 * </ul>
 * All endpoints are mapped under the base path "/api/users".
 * </p>
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final ImageService imageService;

    /**
     * Constructs a UserController with the required dependencies.
     *
     * @param userRepository the repository for user data persistence
     * @param imageService the service for handling image uploads
     */
    public UserController(UserRepository userRepository, ImageService imageService) {
        this.userRepository = userRepository;
        this.imageService = imageService;
    }

    /**
     * Searches for users based on various criteria.
     * <p>
     * All search parameters are optional. If no parameters are provided, returns all users.
     * Multiple parameters can be combined for more specific searches.
     * </p>
     *
     * @param role the user role to filter by (PLAYER, DM, or ADMIN)
     * @param gender the gender to filter by
     * @param country the country of residence to filter by
     * @param birthDate the birth date to filter by in ISO date format
     * @return a ResponseEntity containing a list of users matching the search criteria
     */
// --- 1. SEARCH USERS (Richiesto per le Query Avanzate) ---
    // Esempio: GET /api/users/search?role=ADMIN&country=Italia
    @GetMapping("/search")
    public ResponseEntity<List<AppUser>> searchUsers(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate
    ) {
        Role roleEnum = null;
        if (role != null && !role.isBlank()) {
            try {
                roleEnum = Role.valueOf(role.trim().toUpperCase());
            } catch (Exception e) {

            }
        }

        return ResponseEntity.ok(userRepository.searchUsers(roleEnum, gender, country, birthDate));
    }

    /**
     * Updates the authenticated user's profile information.
     * <p>
     * This endpoint allows users to update their profile details including
     * first name, last name, gender, country, and profile image. The profile
     * image is uploaded to Cloudinary if provided. All fields are optional -
     * only provided fields will be updated.
     * </p>
     * <p>
     * The user is identified from the JWT token in the Authorization header.
     * Example: PUT /api/users/me (Form-Data: firstName="Mario", image=[File])
     * </p>
     *
     * @param firstName the new first name (optional)
     * @param lastName  the new last name (optional)
     * @param gender    the new gender (optional)
     * @param country   the new country (optional)
     * @param image     the new profile image file (optional)
     * @return a ResponseEntity with success message and updated profile information
     */
// --- 2. UPDATE PROFILE (Richiesto: "profile image that can be updated") ---
    // Esempio: PUT /api/users/me (Form-Data: firstName="Mario", image=[File])
    @PutMapping(value = "/me", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateMyProfile(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) MultipartFile image
    ) {

        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails) {
            email = ((UserDetails) principal).getUsername();
        } else {

            email = principal.toString();
        }


        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato nel database"));


        if (firstName != null && !firstName.isBlank()) user.setFirstName(firstName);
        if (lastName != null && !lastName.isBlank()) user.setLastName(lastName);
        if (gender != null && !gender.isBlank()) user.setGender(gender);
        if (country != null && !country.isBlank()) user.setResidencyCountry(country);


        if (image != null && !image.isEmpty()) {
            try {
                String newImageUrl = imageService.uploadImage(image);
                user.setProfileImageUrl(newImageUrl);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("error", "Errore durante il caricamento dell'immagine: " + e.getMessage()));
            }
        }


        userRepository.save(user);

        return ResponseEntity.ok(Map.of(
                "message", "Profilo aggiornato con successo!",
                "firstName", user.getFirstName(),
                "profileImageUrl", (user.getProfileImageUrl() != null ? user.getProfileImageUrl() : "null")
        ));
    }
}