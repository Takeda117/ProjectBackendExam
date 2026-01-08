package it.project.progettobackend.controller;

import it.project.progettobackend.dto.CharacterRequestDTO;
import it.project.progettobackend.dto.CharacterResponseDTO;
import it.project.progettobackend.service.CharacterService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing D&D characters.
 * <p>
 * This controller handles HTTP requests related to D&D characters, including:
 * <ul>
 *   <li>Creating new characters</li>
 *   <li>Retrieving all characters (with sorting) or a specific character by ID</li>
 *   <li>Updating existing characters</li>
 *   <li>Deleting characters</li>
 *   <li>Searching characters by class</li>
 *   <li>Managing character inventory (equipping/unequipping items)</li>
 * </ul>
 * All endpoints are mapped under the base path "/api/characters".
 * Retrieving all characters requires ADMIN role.
 * </p>
 */
@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService characterService;

    /**
     * Constructs a CharacterController with the required CharacterService dependency.
     *
     * @param characterService the service handling character business logic
     */
    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }


    /**
     * Retrieves all characters with optional sorting capabilities.
     *
     * @param sortBy the field name to sort by (default: "id")
     * @param direction the sort direction, either "asc" or "desc" (default: "asc")
     * @return a ResponseEntity containing a list of all characters, sorted as specified
     */
    @GetMapping
    public ResponseEntity<List<CharacterResponseDTO>> getAllCharacters(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return ResponseEntity.ok(characterService.getAllCharacters(sort));
    }


    /**
     * Retrieves a specific character by its unique identifier.
     *
     * @param id the unique identifier of the character
     * @return a ResponseEntity containing the requested character
     */
    @GetMapping("/{id}")
    public ResponseEntity<CharacterResponseDTO> getCharacterById(@PathVariable Long id) {
        return ResponseEntity.ok(characterService.getCharacterById(id));
    }


    /**
     * Creates a new character in the system.
     *
     * @param request the character data transfer object containing character details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created character
     */
    @PostMapping
    public ResponseEntity<CharacterResponseDTO> createCharacter(@Valid @RequestBody CharacterRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(characterService.createCharacter(request));
    }


    /**
     * Updates an existing character with new information.
     *
     * @param id the unique identifier of the character to update
     * @param request the character data transfer object containing updated character details
     * @return a ResponseEntity containing the updated character
     */
    @PutMapping("/{id}")
    public ResponseEntity<CharacterResponseDTO> updateCharacter(@PathVariable Long id, @Valid @RequestBody CharacterRequestDTO request) {
        return ResponseEntity.ok(characterService.updateCharacter(id, request));
    }


    /**
     * Deletes a character from the system by its unique identifier.
     *
     * @param id the unique identifier of the character to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return ResponseEntity.noContent().build();
    }


    /**
     * Searches for characters by their D&D class.
     *
     * @param dndClass the D&D class name to search for
     * @return a ResponseEntity containing a list of characters matching the specified class
     */
    @GetMapping("/search")
    public ResponseEntity<List<CharacterResponseDTO>> searchByClass(@RequestParam String dndClass) {
        return ResponseEntity.ok(characterService.searchByClass(dndClass));
    }


    /**
     * Equips an item to a character's inventory.
     *
     * @param charId the unique identifier of the character
     * @param itemId the unique identifier of the item to equip
     * @return a ResponseEntity containing the updated character with the equipped item
     */
    @PostMapping("/{charId}/equip/{itemId}")
    public ResponseEntity<CharacterResponseDTO> equipItem(@PathVariable Long charId, @PathVariable Long itemId) {
        return ResponseEntity.ok(characterService.equipItem(charId, itemId));
    }


    /**
     * Unequips an item from a character's inventory.
     *
     * @param charId the unique identifier of the character
     * @param itemId the unique identifier of the item to unequip
     * @return a ResponseEntity containing the updated character with the item removed
     */
    @DeleteMapping("/{charId}/equip/{itemId}")
    public ResponseEntity<CharacterResponseDTO> unequipItem(@PathVariable Long charId, @PathVariable Long itemId) {
        return ResponseEntity.ok(characterService.unequipItem(charId, itemId));
    }
}