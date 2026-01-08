package it.project.progettobackend.repository;

import it.project.progettobackend.model.Weapon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Weapon entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations for Weapon entities.
 * Spring Data JPA automatically implements this interface at runtime.
 * </p>
 */
@Repository
public interface WeaponRepository extends JpaRepository<Weapon, Long> {

}