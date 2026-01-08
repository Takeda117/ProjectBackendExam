package it.project.progettobackend.dto;

/**
 * Data Transfer Object for item responses.
 * <p>
 * This record contains complete item information including the unique identifier
 * and a type discriminator that indicates whether the item is a generic item,
 * weapon, or armor. Used for returning item data to API clients.
 * </p>
 *
 * @param id the unique identifier of the item
 * @param name the item name
 * @param weight the weight in pounds
 * @param value the monetary value in gold pieces
 * @param type the item type ("Generic", "Weapon", or "Armor")
 */
public record ItemResponseDTO(
        Long id,
        String name,
        double weight,
        int value,
        String type
) {}