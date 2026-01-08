package it.project.progettobackend.controller;

import it.project.progettobackend.dto.ArmorRequestDTO;
import it.project.progettobackend.dto.ArmorResponseDTO;
import it.project.progettobackend.service.ArmorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing armor items in the D&D application.
 * <p>
 * This controller handles HTTP requests related to armor items, including:
 * <ul>
 *   <li>Creating new armor items</li>
 *   <li>Retrieving all armor items or a specific armor by ID</li>
 *   <li>Deleting armor items</li>
 * </ul>
 * All endpoints are mapped under the base path "/api/armors".
 * </p>
 */
@RestController
@RequestMapping("/api/armors")
public class ArmorController {

    private final ArmorService armorService;

    /**
     * Constructs an ArmorController with the required ArmorService dependency.
     *
     * @param armorService the service handling armor business logic
     */
    public ArmorController(ArmorService armorService) {
        this.armorService = armorService;
    }

    /**
     * Retrieves all armor items available in the system.
     *
     * @return a ResponseEntity containing a list of all armor items
     */
    @GetMapping
    public ResponseEntity<List<ArmorResponseDTO>> getAllArmors() {
        return ResponseEntity.ok(armorService.getAllArmors());
    }

    /**
     * Retrieves a specific armor item by its unique identifier.
     *
     * @param id the unique identifier of the armor
     * @return a ResponseEntity containing the requested armor item
     */
    @GetMapping("/{id}")
    public ResponseEntity<ArmorResponseDTO> getArmorById(@PathVariable Long id) {
        return ResponseEntity.ok(armorService.getArmorById(id));
    }

    /**
     * Creates a new armor item in the system.
     *
     * @param request the armor data transfer object containing the armor details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created armor
     */
    @PostMapping
    public ResponseEntity<ArmorResponseDTO> createArmor(@Valid @RequestBody ArmorRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(armorService.createArmor(request));
    }

    /**
     * Deletes an armor item from the system by its unique identifier.
     *
     * @param id the unique identifier of the armor to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArmor(@PathVariable Long id) {
        armorService.deleteArmor(id);
        return ResponseEntity.noContent().build();
    }
}
