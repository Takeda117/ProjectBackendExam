package it.project.progettobackend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object for spell creation requests.
 * <p>
 * This record contains the information needed to create a D&D spell. If only the name
 * is provided, the service will attempt to fetch spell details from the Open5e API.
 * Otherwise, all provided fields will be used to create a custom spell.
 * </p>
 *
 * @param name the spell name (required, non-blank)
 * @param description the spell description (optional, fetched from API if not provided)
 * @param level the spell level from 0 (cantrip) to 9 (optional)
 * @param school the school of magic such as Evocation, Abjuration (optional)
 * @param castingTime the time required to cast the spell (optional)
 */
public record SpellRequestDTO(
        @NotBlank(message = "Il nome è obbligatorio")
        String name,

        String description,


        @Min(0) @Max(9)
        Integer level,

        String school,

        String castingTime
) {}