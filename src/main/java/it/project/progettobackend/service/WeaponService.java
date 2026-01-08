package it.project.progettobackend.service;

import it.project.progettobackend.dto.WeaponRequestDTO;
import it.project.progettobackend.dto.WeaponResponseDTO;
import it.project.progettobackend.model.Weapon;
import it.project.progettobackend.repository.WeaponRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing weapon-related business logic.
 * <p>
 * This service handles the creation, retrieval, and deletion of weapon items,
 * including conversion between entity and DTO representations. Weapons are
 * specialized items with combat-related properties.
 * </p>
 */
@Service
public class WeaponService {

    private final WeaponRepository weaponRepository;

    /**
     * Constructs a WeaponService with the required WeaponRepository dependency.
     *
     * @param weaponRepository the repository for weapon data persistence
     */
    public WeaponService(WeaponRepository weaponRepository) {
        this.weaponRepository = weaponRepository;
    }


    /**
     * Creates a new weapon from the provided request data.
     *
     * @param request the weapon data transfer object containing weapon details
     * @return the created weapon as a response DTO
     */
    public WeaponResponseDTO createWeapon(WeaponRequestDTO request) {
        Weapon weapon = new Weapon();


        weapon.setName(request.name());

        weapon.setWeight(request.weight());
        weapon.setValue(request.value());


        weapon.setDamageDice(request.damageDice());
        weapon.setDamageType(request.damageType());
        weapon.setRange(request.range());


        Weapon savedWeapon = weaponRepository.save(weapon);


        return convertToDTO(savedWeapon);
    }


    /**
     * Retrieves all weapons available in the system.
     *
     * @return a list of all weapons as response DTOs
     */
    public List<WeaponResponseDTO> getAllWeapons() {
        return weaponRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    /**
     * Retrieves a specific weapon by its unique identifier.
     *
     * @param id the unique identifier of the weapon
     * @return the weapon as a response DTO
     * @throws RuntimeException if the weapon is not found
     */
    public WeaponResponseDTO getWeaponById(Long id) {
        Weapon weapon = weaponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Arma non trovata con ID: " + id));
        return convertToDTO(weapon);
    }


    /**
     * Deletes a weapon from the system by its unique identifier.
     *
     * @param id the unique identifier of the weapon to delete
     * @throws RuntimeException if the weapon is not found
     */
    public void deleteWeapon(Long id) {
        if (!weaponRepository.existsById(id)) {
            throw new RuntimeException("Arma non trovata con ID: " + id);
        }
        weaponRepository.deleteById(id);
    }


    /**
     * Converts a Weapon entity to a WeaponResponseDTO.
     * <p>
     * Helper method that maps entity properties to DTO properties for API responses.
     * Includes both base item properties and weapon-specific combat statistics.
     * </p>
     *
     * @param weapon the weapon entity to convert
     * @return the weapon as a response DTO
     */
    private WeaponResponseDTO convertToDTO(Weapon weapon) {
        return new WeaponResponseDTO(
                weapon.getId(),
                weapon.getName(),
                weapon.getWeight(),
                weapon.getValue(),
                weapon.getDamageDice(),
                weapon.getDamageType(),
                weapon.getRange()
        );
    }
}