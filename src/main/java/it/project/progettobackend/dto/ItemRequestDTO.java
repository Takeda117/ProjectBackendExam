package it.project.progettobackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Data Transfer Object for generic item creation requests.
 * <p>
 * This record contains the basic properties required to create a generic item
 * in the D&D system. Generic items have name, weight, and value, but no specialized
 * properties like weapons or armor.
 * </p>
 *
 * @param name the item name (required, non-blank)
 * @param weight the weight in pounds (must be positive)
 * @param value the monetary value in gold pieces (must be non-negative)
 */
public record ItemRequestDTO(
        @NotBlank(message = "Il nome è obbligatorio")
        String name,

        @Positive(message = "Il peso deve essere positivo")
        double weight,

        @PositiveOrZero(message = "Il valore non può essere negativo")
        int value
) {}