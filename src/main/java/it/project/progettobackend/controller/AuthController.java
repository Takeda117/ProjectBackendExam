package it.project.progettobackend.controller;

import it.project.progettobackend.dto.auth.JwtResponseDTO;
import it.project.progettobackend.dto.auth.LoginRequestDTO;
import it.project.progettobackend.model.AppUser;
import it.project.progettobackend.model.Role;
import it.project.progettobackend.repository.UserRepository;
import it.project.progettobackend.security.JwtUtils;
import it.project.progettobackend.service.ImageService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.Map;

/**
 * REST Controller for authentication and user registration operations.
 * <p>
 * This controller handles user authentication (login) and registration (signup)
 * processes, including JWT token generation and profile image upload via Cloudinary.
 * All endpoints are mapped under the base path "/api/auth".
 * </p>
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final ImageService imageService;

    /**
     * Constructs an AuthController with the required dependencies.
     *
     * @param authenticationManager the Spring Security authentication manager
     * @param userRepository the repository for user data persistence
     * @param passwordEncoder the encoder for password encryption
     * @param jwtUtils the utility for JWT token generation and validation
     * @param imageService the service for handling image uploads
     */
    public AuthController(AuthenticationManager authenticationManager,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtils jwtUtils,
                          ImageService imageService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.imageService = imageService;
    }

    /**
     * Authenticates a user and generates a JWT token.
     * <p>
     * This endpoint validates user credentials and returns a JWT token
     * along with user details if authentication is successful.
     * </p>
     *
     * @param loginRequest the login credentials containing email and password
     * @return a ResponseEntity containing the JWT token and user information
     */
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        AppUser userDetails = (AppUser) authentication.getPrincipal();

        return ResponseEntity.ok(new JwtResponseDTO(
                jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getFirstName(),
                userDetails.getLastName()
        ));
    }

    /**
     * Registers a new user with profile information and optional profile image.
     * <p>
     * This endpoint accepts multipart form data to support file upload for profile images.
     * The user can specify their role (PLAYER, DM, ADMIN) and additional profile information
     * including gender, birth date, and residency country. The profile image is uploaded
     * to Cloudinary if provided.
     * </p>
     * <p>
     * Password is automatically encrypted using BCrypt before storage.
     * Email addresses must be unique in the system.
     * </p>
     *
     * @param email            the user's email address (unique identifier)
     * @param password         the user's password (will be encrypted)
     * @param firstName        the user's first name
     * @param lastName         the user's last name
     * @param roleStr          the user's role (PLAYER, DM, or ADMIN) - defaults to PLAYER if not specified
     * @param gender           the user's gender (optional)
     * @param birthDate        the user's birth date (optional)
     * @param residencyCountry the user's country of residence (optional)
     * @param image            the user's profile image file (optional)
     * @return a ResponseEntity with success message or error details
     */

    @PostMapping(value = "/signup", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registerUser(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam(value = "role", required = false) String roleStr,
            @RequestParam(value = "gender", required = false) String gender,
            @RequestParam(value = "birthDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate,
            @RequestParam(value = "residencyCountry", required = false) String residencyCountry,


            @RequestParam(value = "image", required = false) MultipartFile image
    ) {

        if (userRepository.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Errore: L'email è già in uso!"));
        }

        String imageUrl = null;
        if (image != null && !image.isEmpty()) {
            try {
                imageUrl = imageService.uploadImage(image);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("error", "Errore upload immagine: " + e.getMessage()));
            }
        }

        Role userRole = Role.PLAYER;
        if (roleStr != null && !roleStr.isBlank()) {
            try {
                userRole = Role.valueOf(roleStr.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Ruolo non valido: " + roleStr + " -> PLAYER");
            }
        }

        AppUser user = new AppUser(
                email,
                passwordEncoder.encode(password),
                firstName,
                lastName,
                userRole
        );
        user.setProfileImageUrl(imageUrl);


        user.setGender(gender);
        user.setBirthDate(birthDate);
        user.setResidencyCountry(residencyCountry);


        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Utente registrato come " + userRole + " con dati completi!"));
    }
}