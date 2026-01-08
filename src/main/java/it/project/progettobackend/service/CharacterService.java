package it.project.progettobackend.service;

import it.project.progettobackend.dto.CharacterRequestDTO;
import it.project.progettobackend.dto.CharacterResponseDTO;
import it.project.progettobackend.model.Campaign;
import it.project.progettobackend.model.Character;
import it.project.progettobackend.model.Item;
import it.project.progettobackend.repository.CampaignRepository;
import it.project.progettobackend.repository.CharacterRepository;
import it.project.progettobackend.repository.ItemRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing character-related business logic.
 * <p>
 * This service handles the creation, retrieval, updating, deletion, and searching
 * of D&D characters, as well as managing character inventories (equipping and
 * unequipping items). It coordinates between multiple repositories and includes
 * conversion between entity and DTO representations.
 * </p>
 */
@Service
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final CampaignRepository campaignRepository;
    private final ItemRepository itemRepository;


    /**
     * Constructs a CharacterService with the required dependencies.
     *
     * @param characterRepository the repository for character data persistence
     * @param campaignRepository  the repository for campaign data persistence
     * @param itemRepository      the item repository for item data persistence
     */
    public CharacterService(CharacterRepository characterRepository,
                            CampaignRepository campaignRepository,
                            ItemRepository itemRepository) {
        this.characterRepository = characterRepository;
        this.campaignRepository = campaignRepository;
        this.itemRepository = itemRepository;
    }


    public CharacterResponseDTO createCharacter(CharacterRequestDTO request) {
        Character character = new Character(
                request.name(),
                request.race(),
                request.dndClass(),
                request.level(),
                request.strength()
        );

        if (request.campaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.campaignId())
                    .orElseThrow(() -> new RuntimeException("Campagna non trovata con ID: " + request.campaignId()));
            character.setCampaign(campaign);
        }

        Character savedCharacter = characterRepository.save(character);
        return convertToResponseDTO(savedCharacter);
    }


    public List<CharacterResponseDTO> getAllCharacters(Sort sort) {
        return characterRepository.findAll(sort)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }


    public CharacterResponseDTO getCharacterById(Long id) {
        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaggio non trovato con ID: " + id));
        return convertToResponseDTO(character);
    }


    public CharacterResponseDTO updateCharacter(Long id, CharacterRequestDTO request) {
        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaggio non trovato con ID: " + id));

        character.setName(request.name());
        character.setRace(request.race());
        character.setDndClass(request.dndClass());
        character.setLevel(request.level());
        character.setStrength(request.strength());

        if (request.campaignId() != null) {
            Campaign campaign = campaignRepository.findById(request.campaignId())
                    .orElseThrow(() -> new RuntimeException("Campagna non trovata con ID: " + request.campaignId()));
            character.setCampaign(campaign);
        } else {
            character.setCampaign(null);
        }

        Character updatedCharacter = characterRepository.save(character);
        return convertToResponseDTO(updatedCharacter);
    }


    public void deleteCharacter(Long id) {
        if (!characterRepository.existsById(id)) {
            throw new RuntimeException("Personaggio non trovato con ID: " + id);
        }
        characterRepository.deleteById(id);
    }


    public List<CharacterResponseDTO> searchByClass(String dndClass) {
        return characterRepository.findByDndClass(dndClass)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }


    public CharacterResponseDTO equipItem(Long characterId, Long itemId) {
        Character character = characterRepository.findById(characterId)
                .orElseThrow(() -> new RuntimeException("Personaggio non trovato con ID: " + characterId));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Oggetto non trovato con ID: " + itemId));


        character.getInventory().add(item);

        Character savedCharacter = characterRepository.save(character);
        return convertToResponseDTO(savedCharacter);
    }


    /**
     * Unequips an item from a character's inventory.
     * <p>
     * Removes the specified item from the character's inventory set. This does
     * not delete the item, only removes the association.
     * </p>
     *
     * @param characterId the unique identifier of the character
     * @param itemId the unique identifier of the item to unequip
     * @return the updated character with the item removed from inventory
     * @throws RuntimeException if the character or item is not found
     */
    public CharacterResponseDTO unequipItem(Long characterId, Long itemId) {
        Character character = characterRepository.findById(characterId)
                .orElseThrow(() -> new RuntimeException("Personaggio non trovato con ID: " + characterId));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Oggetto non trovato con ID: " + itemId));

        character.getInventory().remove(item);

        Character savedCharacter = characterRepository.save(character);
        return convertToResponseDTO(savedCharacter);
    }


    /**
     * Converts a Character entity to a CharacterResponseDTO.
     * <p>
     * Helper method that maps entity properties to DTO properties for API responses.
     * Includes the campaign title if the character is associated with a campaign,
     * or null if not.
     * </p>
     *
     * @param character the character entity to convert
     * @return the character as a response DTO
     */
    private CharacterResponseDTO convertToResponseDTO(Character character) {
        String campaignTitle = (character.getCampaign() != null) ? character.getCampaign().getTitle() : null;

        return new CharacterResponseDTO(
                character.getId(),
                character.getName(),
                character.getRace(),
                character.getDndClass(),
                character.getLevel(),
                character.getStrength(),
                campaignTitle
        );
    }
}