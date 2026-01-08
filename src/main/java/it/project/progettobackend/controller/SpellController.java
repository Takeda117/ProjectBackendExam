package it.project.progettobackend.controller;

import it.project.progettobackend.dto.SpellRequestDTO;
import it.project.progettobackend.dto.SpellResponseDTO;
import it.project.progettobackend.service.SpellService;
import jakarta.validation.Valid; // Importante per la validazione!
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing spells in the D&D application.
 * <p>
 * This controller handles HTTP requests related to spells, including:
 * <ul>
 *   <li>Creating new spells (with optional Open5e API integration)</li>
 *   <li>Retrieving all spells</li>
 *   <li>Deleting spells</li>
 * </ul>
 * When creating a spell, if only the name is provided, the controller
 * can automatically fetch spell details from the Open5e API.
 * All endpoints are mapped under the base path "/api/spells".
 * </p>
 */
@RestController
@RequestMapping("/api/spells")
public class SpellController {

    private final SpellService spellService;

    /**
     * Constructs a SpellController with the required SpellService dependency.
     *
     * @param spellService the service handling spell business logic
     */
    public SpellController(SpellService spellService) {
        this.spellService = spellService;
    }

    /**
     * Retrieves all spells available in the system.
     *
     * @return a ResponseEntity containing a list of all spells
     */
    @GetMapping
    public ResponseEntity<List<SpellResponseDTO>> getAllSpells() {
        return ResponseEntity.ok(spellService.getAllSpells());
    }

    /**
     * Creates a new spell in the system.
     * <p>
     * If the request contains only a spell name, the service will attempt to fetch
     * spell details from the Open5e API. Otherwise, all provided spell details will be used.
     * </p>
     *
     * @param request the spell data transfer object containing spell details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created spell
     */
    @PostMapping
    public ResponseEntity<SpellResponseDTO> createSpell(@Valid @RequestBody SpellRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(spellService.createSpell(request));
    }

    /**
     * Deletes a spell from the system by its unique identifier.
     *
     * @param id the unique identifier of the spell to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpell(@PathVariable Long id) {
        spellService.deleteSpell(id);
        return ResponseEntity.noContent().build();
    }
}