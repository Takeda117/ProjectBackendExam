package it.project.progettobackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * Data Transfer Object for campaign creation and update requests.
 * <p>
 * This record contains the essential information needed to create or update a D&D campaign,
 * including title, description, and start date.
 * </p>
 *
 * @param title the campaign title (required, non-blank)
 * @param description the campaign description (optional, maximum 1000 characters)
 * @param startDate the date when the campaign starts (optional)
 */
public record CampaignRequestDTO(
        @NotBlank(message = "Il titolo è obbligatorio")
        String title,

        @Size(max = 1000, message = "La descrizione è troppo lunga")
        String description,

        LocalDate startDate
) {}