package it.project.progettobackend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * Data Transfer Object for character creation and update requests.
 * <p>
 * This record contains the essential information needed to create or update a D&D character,
 * including basic stats, class, race, and optional campaign association.
 * </p>
 *
 * @param name the character name (required, non-blank)
 * @param race the character's race such as Human, Elf, Dwarf (required)
 * @param dndClass the D&D class such as Fighter, Wizard, Rogue (required)
 * @param level the character level (minimum 1)
 * @param strength the strength ability score (minimum 1)
 * @param campaignId the ID of the campaign this character belongs to (optional)
 */
public record CharacterRequestDTO(
        @NotBlank(message = "Il nome non può essere vuoto")
        String name,

        @NotBlank(message = "La razza è obbligatoria")
        String race,

        @NotBlank(message = "La classe D&D è obbligatoria")
        String dndClass,

        @Min(value = 1, message = "Il livello minimo è 1")
        int level,

        @Min(value = 1, message = "La forza minima è 1")
        int strength,


        Long campaignId
) {}