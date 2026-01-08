package it.project.progettobackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Data Transfer Object for weapon creation requests.
 * <p>
 * This record contains all the necessary information to create a new weapon item,
 * including base item properties (name, weight, value) and weapon-specific combat
 * statistics such as damage dice, damage type, and range.
 * </p>
 *
 * @param name the weapon name (required, non-blank)
 * @param weight the weight in pounds (must be positive)
 * @param value the monetary value in gold pieces (must be non-negative)
 * @param damageDice the damage dice notation such as "1d8" or "2d6" (required)
 * @param damageType the type of damage such as Slashing, Piercing, or Bludgeoning (required)
 * @param range the weapon range in feet (must be non-negative, 0 for melee weapons)
 */
public record WeaponRequestDTO(
        @NotBlank(message = "Il nome è obbligatorio")
        String name,


        @Positive(message = "Il peso deve essere positivo")
        double weight,

        @PositiveOrZero(message = "Il valore non può essere negativo")
        int value,

        @NotBlank(message = "Il dado danno è obbligatorio")
        String damageDice,

        @NotBlank(message = "Il tipo di danno è obbligatorio")
        String damageType,

        @PositiveOrZero(message = "Il range non può essere negativo")
        int range
) {}