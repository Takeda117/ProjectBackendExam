package it.project.progettobackend.dto;


/**
 * Data Transfer Object for character responses.
 * <p>
 * This record contains complete character information including the unique identifier
 * and all character properties. Used for returning character data to API clients.
 * Includes the campaign title if the character is associated with a campaign.
 * </p>
 *
 * @param id the unique identifier of the character
 * @param name the character name
 * @param race the character's race
 * @param dndClass the D&D class
 * @param level the character level
 * @param strength the strength ability score
 * @param campaignTitle the title of the campaign this character belongs to (null if not assigned)
 */
public record CharacterResponseDTO(
        Long id,
        String name,
        String race,
        String dndClass,
        int level,
        int strength,
        String campaignTitle
) {}
