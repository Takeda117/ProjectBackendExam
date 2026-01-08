package it.project.progettobackend.repository;

import it.project.progettobackend.model.Spell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Spell entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations for Spell entities.
 * Spring Data JPA automatically implements this interface at runtime.
 * </p>
 */
@Repository
public interface SpellRepository extends JpaRepository<Spell, Long> {
}