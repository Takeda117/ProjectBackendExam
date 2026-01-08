package it.project.progettobackend.service;

import it.project.progettobackend.dto.CampaignRequestDTO;
import it.project.progettobackend.dto.CampaignResponseDTO;
import it.project.progettobackend.dto.CharacterSummaryDTO;
import it.project.progettobackend.model.Campaign;
import it.project.progettobackend.model.Character;
import it.project.progettobackend.repository.CampaignRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing campaign-related business logic.
 * <p>
 * This service handles the creation, retrieval, updating, deletion, and searching
 * of campaigns, including conversion between entity and DTO representations.
 * </p>
 */
@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    /**
     * Constructs a CampaignService with the required CampaignRepository dependency.
     *
     * @param campaignRepository the repository for campaign data persistence
     */
    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    /**
     * Creates a new campaign from the provided request data.
     *
     * @param request the campaign data transfer object containing campaign details
     * @return the created campaign as a response DTO
     */
    public CampaignResponseDTO createCampaign(CampaignRequestDTO request) {
        Campaign campaign = new Campaign(request.title(), request.description(), request.startDate());
        Campaign savedCampaign = campaignRepository.save(campaign);
        return convertToResponseDTO(savedCampaign);
    }

    /**
     * Retrieves all campaigns available in the system.
     *
     * @return a list of all campaigns as response DTOs
     */
    public List<CampaignResponseDTO> getAllCampaigns() {
        return campaignRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific campaign by its unique identifier.
     *
     * @param id the unique identifier of the campaign
     * @return the campaign as a response DTO
     * @throws RuntimeException if the campaign is not found
     */
    public CampaignResponseDTO getCampaignById(Long id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campagna non trovata con ID: " + id));
        return convertToResponseDTO(campaign);
    }

    /**
     * Updates an existing campaign with new information.
     *
     * @param id the unique identifier of the campaign to update
     * @param request the campaign data transfer object containing updated campaign details
     * @return the updated campaign as a response DTO
     * @throws RuntimeException if the campaign is not found
     */
    public CampaignResponseDTO updateCampaign(Long id, CampaignRequestDTO request) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campagna non trovata con ID: " + id));

        campaign.setTitle(request.title());
        campaign.setDescription(request.description());
        campaign.setStartDate(request.startDate());

        Campaign updatedCampaign = campaignRepository.save(campaign);
        return convertToResponseDTO(updatedCampaign);
    }

    /**
     * Deletes a campaign from the system by its unique identifier.
     * <p>
     * Campaigns with active characters cannot be deleted to maintain data integrity.
     * </p>
     *
     * @param id the unique identifier of the campaign to delete
     * @throws RuntimeException if the campaign is not found or has active characters
     */
    public void deleteCampaign(Long id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campagna non trovata con ID: " + id));

        if (campaign.getCharacters() != null && !campaign.getCharacters().isEmpty()) {
            throw new RuntimeException("Impossibile cancellare: ci sono personaggi attivi!");
        }
        campaignRepository.delete(campaign);
    }


    /**
     * Searches for campaigns by their start date.
     *
     * @param startDate the minimum start date to filter campaigns
     * @return a list of campaigns starting on or after the specified date
     */
    public List<CampaignResponseDTO> searchByDate(LocalDate startDate) {
        return campaignRepository.findStartingAfter(startDate).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converts a Campaign entity to a CampaignResponseDTO.
     * <p>
     * Helper method that maps entity properties to DTO properties for API responses.
     * Characters are converted to summary DTOs to avoid sending excessive data.
     * Safely handles null character lists.
     * </p>
     *
     * @param campaign the campaign entity to convert
     * @return the campaign as a response DTO with character summaries
     */
    private CampaignResponseDTO convertToResponseDTO(Campaign campaign) {
        List<Character> chars = campaign.getCharacters();
        if (chars == null) chars = Collections.emptyList();

        List<CharacterSummaryDTO> characterSummaries = chars.stream()
                .map(c -> new CharacterSummaryDTO(c.getId(), c.getName(), c.getLevel()))
                .collect(Collectors.toList());

        return new CampaignResponseDTO(
                campaign.getId(),
                campaign.getTitle(),
                campaign.getDescription(),
                campaign.getStartDate(),
                characterSummaries
        );
    }
}