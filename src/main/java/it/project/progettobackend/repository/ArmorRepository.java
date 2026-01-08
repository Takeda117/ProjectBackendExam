package it.project.progettobackend.repository;

import it.project.progettobackend.model.Armor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Armor entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations for Armor entities.
 * Spring Data JPA automatically implements this interface at runtime.
 * </p>
 */
@Repository
public interface ArmorRepository extends JpaRepository<Armor, Long> {

}