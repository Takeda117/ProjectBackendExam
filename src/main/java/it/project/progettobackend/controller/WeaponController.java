package it.project.progettobackend.controller;

import it.project.progettobackend.dto.WeaponRequestDTO;
import it.project.progettobackend.dto.WeaponResponseDTO;
import it.project.progettobackend.service.WeaponService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing weapon items in the D&D application.
 * <p>
 * This controller handles HTTP requests related to weapons, including:
 * <ul>
 *   <li>Creating new weapons with damage statistics</li>
 *   <li>Retrieving all weapons</li>
 *   <li>Deleting weapons</li>
 * </ul>
 * Weapons are specialized items that extend the base Item class with
 * additional properties like damage dice, damage type, and range.
 * All endpoints are mapped under the base path "/api/weapons".
 * </p>
 */
@RestController
@RequestMapping("/api/weapons")
public class WeaponController {

    private final WeaponService weaponService;

    /**
     * Constructs a WeaponController with the required WeaponService dependency.
     *
     * @param weaponService the service handling weapon business logic
     */
    public WeaponController(WeaponService weaponService) {
        this.weaponService = weaponService;
    }

    /**
     * Retrieves all weapons available in the system.
     *
     * @return a ResponseEntity containing a list of all weapons
     */

    @GetMapping
    public ResponseEntity<List<WeaponResponseDTO>> getAllWeapons() {
        return ResponseEntity.ok(weaponService.getAllWeapons());
    }

    /**
     * Creates a new weapon in the system.
     *
     * @param request the weapon data transfer object containing weapon details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created weapon
     */

    @PostMapping
    public ResponseEntity<WeaponResponseDTO> createWeapon(@Valid @RequestBody WeaponRequestDTO request) {
        WeaponResponseDTO newWeapon = weaponService.createWeapon(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newWeapon);
    }

    /**
     * Deletes a weapon from the system by its unique identifier.
     *
     * @param id the unique identifier of the weapon to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWeapon(@PathVariable Long id) {

        weaponService.deleteWeapon(id);
        return ResponseEntity.noContent().build();
    }
}