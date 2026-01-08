package it.project.progettobackend.dto;

/**
 * Data Transfer Object for weapon responses.
 * <p>
 * This record contains complete weapon information including the unique identifier
 * and all weapon properties. Used for returning weapon data to API clients.
 * </p>
 *
 * @param id the unique identifier of the weapon
 * @param name the weapon name
 * @param weight the weight in pounds
 * @param value the monetary value in gold pieces
 * @param damageDice the damage dice notation (e.g., "1d8", "2d6")
 * @param damageType the type of damage dealt (Slashing, Piercing, or Bludgeoning)
 * @param range the weapon range in feet (0 for melee weapons)
 */
public record WeaponResponseDTO(
        Long id,
        String name,
        double weight,
        int value,
        String damageDice,
        String damageType,
        int range
) {}