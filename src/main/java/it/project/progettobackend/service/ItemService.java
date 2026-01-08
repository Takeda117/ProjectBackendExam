package it.project.progettobackend.service;

import it.project.progettobackend.dto.ItemRequestDTO;
import it.project.progettobackend.dto.ItemResponseDTO;
import it.project.progettobackend.model.Armor;
import it.project.progettobackend.model.Item;
import it.project.progettobackend.model.Weapon;
import it.project.progettobackend.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing item-related business logic.
 * <p>
 * This service handles the creation, retrieval, and deletion of generic items,
 * including conversion between entity and DTO representations. Items can be
 * generic, weapons, or armor, and the type is determined dynamically.
 * </p>
 */
@Service
public class ItemService {

    private final ItemRepository itemRepository;

    /**
     * Constructs an ItemService with the required ItemRepository dependency.
     *
     * @param itemRepository the repository for item data persistence
     */
    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }


    /**
     * Creates a new generic item from the provided request data.
     *
     * @param request the item data transfer object containing item details
     * @return the created item as a response DTO
     */
    public ItemResponseDTO createGenericItem(ItemRequestDTO request) {
        Item item = new Item();
        item.setName(request.name());
        item.setWeight(request.weight());
        item.setValue(request.value());

        Item savedItem = itemRepository.save(item);
        return convertToDTO(savedItem);
    }


    /**
     * Retrieves all items available in the system.
     *
     * @return a list of all items as response DTOs
     */
    public List<ItemResponseDTO> getAllItems() {
        return itemRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    /**
     * Retrieves a specific item by its unique identifier.
     *
     * @param id the unique identifier of the item
     * @return the item as a response DTO
     * @throws RuntimeException if the item is not found
     */
    public ItemResponseDTO getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Oggetto non trovato con ID: " + id));
        return convertToDTO(item);
    }


    /**
     * Deletes an item from the system by its unique identifier.
     *
     * @param id the unique identifier of the item to delete
     * @throws RuntimeException if the item is not found
     */
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Oggetto non trovato con ID: " + id);
        }
        itemRepository.deleteById(id);
    }


    /**
     * Converts an Item entity to an ItemResponseDTO with type identification.
     * <p>
     * Helper method that maps entity properties to DTO properties for API responses.
     * Uses instanceof checks to determine the concrete type of the item and sets
     * the type field accordingly ("Generic", "Weapon", or "Armor").
     * </p>
     *
     * @param item the item entity to convert (can be Item, Weapon, or Armor)
     * @return the item as a response DTO with type information
     */
    private ItemResponseDTO convertToDTO(Item item) {
        String type = "Generic";

        if (item instanceof Weapon) {
            type = "Weapon";
        } else if (item instanceof Armor) {
            type = "Armor";
        }

        return new ItemResponseDTO(
                item.getId(),
                item.getName(),
                item.getWeight(),
                item.getValue(),
                type
        );
    }
}