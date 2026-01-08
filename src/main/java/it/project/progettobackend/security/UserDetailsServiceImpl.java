package it.project.progettobackend.security;

import it.project.progettobackend.model.AppUser;
import it.project.progettobackend.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Spring Security's UserDetailsService.
 * <p>
 * This service is responsible for loading user-specific data during authentication.
 * It retrieves user information from the database based on the email address and
 * returns it as a UserDetails object that Spring Security can use for authentication
 * and authorization.
 * </p>
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     * Constructs the UserDetailsServiceImpl with required dependencies.
     *
     * @param userRepository the repository for accessing user data
     */
    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Loads user details by email address.
     * <p>
     * This method is called by Spring Security during authentication to retrieve
     * user information. It searches for a user by email and returns the AppUser
     * entity which implements UserDetails.
     * </p>
     *
     * @param email the email address of the user to load
     * @return the UserDetails object containing user information
     * @throws UsernameNotFoundException if no user is found with the given email
     */
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato con email: " + email));


        return user;
    }
}