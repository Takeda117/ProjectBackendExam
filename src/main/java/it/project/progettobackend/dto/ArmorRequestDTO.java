package it.project.progettobackend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Data Transfer Object for armor creation requests.
 * <p>
 * This record contains all the necessary information to create a new armor item,
 * including base item properties (name, weight, value) and armor-specific attributes
 * such as armor class, category, strength requirement, and stealth disadvantage.
 * </p>
 * <p>
 * All fields are validated with Jakarta Bean Validation annotations to ensure
 * data integrity before processing.
 * </p>
 *
 * @param name the armor name (required, non-blank)
 * @param weight the weight in pounds (must be positive)
 * @param value the monetary value in gold pieces (must be non-negative)
 * @param armorClass the armor class bonus provided (minimum 10)
 * @param category the armor category such as Light, Medium, or Heavy (required)
 * @param strengthRequirement the minimum strength required to wear the armor (non-negative)
 * @param stealthDisadvantage whether the armor imposes disadvantage on stealth checks
 */
public record ArmorRequestDTO(

        @NotBlank(message = "Il nome è obbligatorio")
        String name,

        @Positive(message = "Il peso deve essere positivo")
        double weight,

        @PositiveOrZero(message = "Il valore non può essere negativo")
        int value,


        @Min(value = 10, message = "La classe armatura (AC) base minima è 10")
        int armorClass,

        @NotBlank(message = "La categoria è obbligatoria (es. Leggera, Media, Pesante)")
        String category,

        @PositiveOrZero
        int strengthRequirement,

        boolean stealthDisadvantage
) {}
