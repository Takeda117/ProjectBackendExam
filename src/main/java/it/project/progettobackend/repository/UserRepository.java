package it.project.progettobackend.repository;

import it.project.progettobackend.model.AppUser;
import it.project.progettobackend.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for AppUser entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations and includes
 * custom queries for user authentication and advanced search capabilities.
 * </p>
 */
@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {
    /**
     * Finds a user by their email address.
     *
     * @param email the email address to search for
     * @return an Optional containing the user if found, empty otherwise
     */
    Optional<AppUser> findByEmail(String email);

    /**
     * Checks if a user exists with the given email address.
     *
     * @param email the email address to check
     * @return true if a user with the email exists, false otherwise
     */
    boolean existsByEmail(String email);


    /**
     * Searches for users based on multiple optional criteria.
     * <p>
     * All parameters are optional. If a parameter is null, it is ignored in the search.
     * The country parameter supports partial matching.
     * </p>
     *
     * @param role the role to filter by (optional)
     * @param gender the gender to filter by (optional)
     * @param country the country to filter by with partial matching (optional)
     * @param birthDate the exact birth date to filter by (optional)
     * @return a list of users matching the specified criteria
     */
    @Query("SELECT u FROM AppUser u WHERE " +
            "(:role IS NULL OR u.role = :role) AND " +
            "(:gender IS NULL OR u.gender = :gender) AND " +
            "(:country IS NULL OR LOWER(u.residencyCountry) LIKE LOWER(CONCAT('%', :country, '%'))) AND " +
            "(:birthDate IS NULL OR u.birthDate = :birthDate)")
    List<AppUser> searchUsers(@Param("role") Role role,
                              @Param("gender") String gender,
                              @Param("country") String country,
                              @Param("birthDate") LocalDate birthDate);
}