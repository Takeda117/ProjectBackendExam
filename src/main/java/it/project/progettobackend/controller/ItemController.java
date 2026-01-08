package it.project.progettobackend.controller;

import it.project.progettobackend.dto.ItemRequestDTO;
import it.project.progettobackend.dto.ItemResponseDTO;
import it.project.progettobackend.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing generic items in the D&D application.
 * <p>
 * This controller handles HTTP requests related to items, including:
 * <ul>
 *   <li>Creating new generic items</li>
 *   <li>Retrieving all items or a specific item by ID</li>
 *   <li>Deleting items</li>
 * </ul>
 * All endpoints are mapped under the base path "/api/items".
 * </p>
 */
@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    /**
     * Constructs an ItemController with the required ItemService dependency.
     *
     * @param itemService the service handling item business logic
     */
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }


    /**
     * Retrieves all items available in the system.
     *
     * @return a ResponseEntity containing a list of all items
     */
    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    /**
     * Retrieves a specific item by its unique identifier.
     *
     * @param id the unique identifier of the item
     * @return a ResponseEntity containing the requested item
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }


    /**
     * Creates a new generic item in the system.
     *
     * @param request the item data transfer object containing item details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created item
     */
    @PostMapping
    public ResponseEntity<ItemResponseDTO> createGenericItem(@Valid @RequestBody ItemRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.createGenericItem(request));
    }

    /**
     * Deletes an item from the system by its unique identifier.
     * <p>
     * If the item is equipped by any characters, it will be removed from their inventories as well.
     * </p>
     *
     * @param id the unique identifier of the item to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}