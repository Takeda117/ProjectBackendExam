package it.project.progettobackend.dto;

/**
 * Data Transfer Object for armor responses.
 * <p>
 * This record contains complete armor information including the unique identifier
 * and all armor properties. Used for returning armor data to API clients.
 * </p>
 *
 * @param id the unique identifier of the armor
 * @param name the armor name
 * @param weight the weight in pounds
 * @param value the monetary value in gold pieces
 * @param armorClass the armor class bonus provided by this armor
 * @param category the armor category (Light, Medium, or Heavy)
 * @param strengthRequirement the minimum strength required to wear this armor
 * @param stealthDisadvantage whether the armor imposes disadvantage on stealth checks
 */
public record ArmorResponseDTO(
        Long id,
        String name,
        double weight,
        int value,
        int armorClass,
        String category,
        int strengthRequirement,
        boolean stealthDisadvantage
) {}