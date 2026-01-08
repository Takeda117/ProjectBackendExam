package it.project.progettobackend.repository;

import it.project.progettobackend.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Repository interface for Item entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations and includes
 * custom methods for managing item-character relationships.
 * </p>
 */
@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    /**
     * Removes an item from all character inventories.
     * <p>
     * This is a native SQL query that deletes all associations between the specified
     * item and any characters. This is typically called before deleting an item to
     * maintain referential integrity.
     * </p>
     *
     * @param itemId the ID of the item to remove from all inventories
     */
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM character_items WHERE item_id = :itemId", nativeQuery = true)
    void removeFromAllInventories(Long itemId);
}