package it.project.progettobackend.dto;

/**
 * Data Transfer Object for spell responses.
 * <p>
 * This record contains complete spell information including the unique identifier
 * and all spell properties. Used for returning spell data to API clients.
 * </p>
 *
 * @param id the unique identifier of the spell
 * @param name the spell name
 * @param description the spell description
 * @param level the spell level (0 for cantrips, 1-9 for leveled spells)
 * @param school the school of magic
 * @param castingTime the time required to cast the spell
 */
public record SpellResponseDTO(
        Long id,
        String name,
        String description,
        int level,
        String school,
        String castingTime
) {}