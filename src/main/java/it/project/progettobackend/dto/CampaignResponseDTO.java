package it.project.progettobackend.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object for campaign responses.
 * <p>
 * This record contains complete campaign information including the unique identifier,
 * campaign details, and a list of associated character summaries. Used for returning
 * campaign data to API clients.
 * </p>
 *
 * @param id the unique identifier of the campaign
 * @param title the campaign title
 * @param description the campaign description
 * @param startDate the date when the campaign starts
 * @param characters the list of characters participating in this campaign (as summaries)
 */
public record CampaignResponseDTO(
        Long id,
        String title,
        String description,
        LocalDate startDate,
        List<CharacterSummaryDTO> characters
) {}