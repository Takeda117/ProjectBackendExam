package it.project.progettobackend.dto;


/**
 * Data Transfer Object for character summary information.
 * <p>
 * This lightweight record contains only essential character information (ID, name, level)
 * and is used when full character details are not needed, such as when listing characters
 * within a campaign response to avoid excessive data transfer.
 * </p>
 *
 * @param id the unique identifier of the character
 * @param name the character name
 * @param level the character level
 */
public record CharacterSummaryDTO(
        Long id,
        String name,
        int level
) {}
