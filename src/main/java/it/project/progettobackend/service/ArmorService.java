package it.project.progettobackend.service;

import it.project.progettobackend.dto.ArmorRequestDTO;
import it.project.progettobackend.dto.ArmorResponseDTO;
import it.project.progettobackend.model.Armor;
import it.project.progettobackend.repository.ArmorRepository; // Assicurati di aver creato questo Repository!
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing armor-related business logic.
 * <p>
 * This service handles the creation, retrieval, and deletion of armor items,
 * including conversion between entity and DTO representations.
 * </p>
 */
@Service
public class ArmorService {

    private final ArmorRepository armorRepository;

    /**
     * Constructs an ArmorService with the required ArmorRepository dependency.
     *
     * @param armorRepository the repository for armor data persistence
     */
    public ArmorService(ArmorRepository armorRepository) {
        this.armorRepository = armorRepository;
    }


    /**
     * Creates a new armor item from the provided request data.
     *
     * @param request the armor data transfer object containing armor details
     * @return the created armor as a response DTO
     */
    public ArmorResponseDTO createArmor(ArmorRequestDTO request) {
        Armor armor = new Armor();


        armor.setName(request.name());
        armor.setWeight(request.weight());
        armor.setValue(request.value());


        armor.setArmorClass(request.armorClass());
        armor.setCategory(request.category());
        armor.setStrengthRequirement(request.strengthRequirement());
        armor.setStealthDisadvantage(request.stealthDisadvantage());

        Armor savedArmor = armorRepository.save(armor);
        return convertToDTO(savedArmor);
    }


    /**
     * Retrieves all armor items available in the system.
     *
     * @return a list of all armors as response DTOs
     */
    public List<ArmorResponseDTO> getAllArmors() {
        return armorRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    /**
     * Retrieves a specific armor item by its unique identifier.
     *
     * @param id the unique identifier of the armor
     * @return the armor as a response DTO
     * @throws RuntimeException if the armor is not found
     */
    public ArmorResponseDTO getArmorById(Long id) {
        Armor armor = armorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Armatura non trovata con ID: " + id));
        return convertToDTO(armor);
    }


    /**
     * Deletes an armor item from the system by its unique identifier.
     *
     * @param id the unique identifier of the armor to delete
     * @throws RuntimeException if the armor is not found
     */
    public void deleteArmor(Long id) {
        if (!armorRepository.existsById(id)) {
            throw new RuntimeException("Armatura non trovata con ID: " + id);
        }
        armorRepository.deleteById(id);
    }


    /**
     * Converts an Armor entity to an ArmorResponseDTO.
     *
     * @param armor the armor entity to convert
     * @return the armor response DTO
     */
    private ArmorResponseDTO convertToDTO(Armor armor) {
        return new ArmorResponseDTO(
                armor.getId(),
                armor.getName(),
                armor.getWeight(),
                armor.getValue(),
                armor.getArmorClass(),
                armor.getCategory(),
                armor.getStrengthRequirement(),
                armor.isStealthDisadvantage()
        );
    }
}