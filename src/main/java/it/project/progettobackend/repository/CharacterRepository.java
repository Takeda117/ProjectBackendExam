package it.project.progettobackend.repository;

import it.project.progettobackend.model.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Character entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations and includes
 * custom queries for character-specific searches.
 * </p>
 */
@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {

    /**
     * Finds all characters owned by a specific user.
     *
     * @param userId the user's unique identifier
     * @return a list of characters owned by the user
     */
    List<Character> findByUserId(Long userId);


    /**
     * Finds characters by D&D class using case-insensitive partial matching.
     *
     * @param dndClass the D&D class to search for (partial match supported)
     * @return a list of characters matching the class
     */
    @Query("SELECT c FROM Character c WHERE LOWER(c.dndClass) LIKE LOWER(CONCAT('%', :dndClass, '%'))")
    List<Character> findByDndClass(@Param("dndClass") String dndClass);


    /**
     * Searches for characters based on multiple optional criteria.
     * <p>
     * All parameters are optional. If a parameter is null, it is ignored in the search.
     * </p>
     *
     * @param name the character name to search for (optional, partial match)
     * @param dndClass the D&D class to filter by (optional, exact match)
     * @param minLevel the minimum character level (optional)
     * @return a list of characters matching the specified criteria
     */
    @Query("SELECT c FROM Character c WHERE " +
            "(:name IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:dndClass IS NULL OR c.dndClass = :dndClass) AND " +
            "(:minLevel IS NULL OR c.level >= :minLevel)")
    List<Character> searchCharacters(@Param("name") String name,
                                     @Param("dndClass") String dndClass,
                                     @Param("minLevel") Integer minLevel);
}

