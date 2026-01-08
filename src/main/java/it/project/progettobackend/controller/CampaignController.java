package it.project.progettobackend.controller;

import it.project.progettobackend.dto.CampaignRequestDTO;
import it.project.progettobackend.dto.CampaignResponseDTO;
import it.project.progettobackend.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for managing D&D campaigns.
 * <p>
 * This controller handles HTTP requests related to campaigns, including:
 * <ul>
 *   <li>Creating new campaigns</li>
 *   <li>Retrieving all campaigns or a specific campaign by ID</li>
 *   <li>Updating existing campaigns</li>
 *   <li>Deleting campaigns</li>
 *   <li>Searching campaigns by start date</li>
 * </ul>
 * All endpoints are mapped under the base path "/api/campaigns".
 * Campaign creation requires DM or ADMIN role.
 * </p>
 */
@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    /**
     * Constructs a CampaignController with the required CampaignService dependency.
     *
     * @param campaignService the service handling campaign business logic
     */
    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    /**
     * Retrieves all campaigns available in the system.
     *
     * @return a ResponseEntity containing a list of all campaigns
     */
    @GetMapping
    public ResponseEntity<List<CampaignResponseDTO>> getAllCampaigns() {
        return ResponseEntity.ok(campaignService.getAllCampaigns());
    }

    /**
     * Retrieves a specific campaign by its unique identifier.
     *
     * @param id the unique identifier of the campaign
     * @return a ResponseEntity containing the requested campaign
     */
    @GetMapping("/{id}")
    public ResponseEntity<CampaignResponseDTO> getCampaignById(@PathVariable Long id) {
        return ResponseEntity.ok(campaignService.getCampaignById(id));
    }

    /**
     * Creates a new campaign in the system.
     *
     * @param request the campaign data transfer object containing campaign details
     * @return a ResponseEntity with HTTP status 201 (Created) containing the created campaign
     */
    @PostMapping
    public ResponseEntity<CampaignResponseDTO> createCampaign(@Valid @RequestBody CampaignRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(campaignService.createCampaign(request));
    }

    /**
     * Updates an existing campaign with new information.
     *
     * @param id the unique identifier of the campaign to update
     * @param request the campaign data transfer object containing updated campaign details
     * @return a ResponseEntity containing the updated campaign
     */
    @PutMapping("/{id}")
    public ResponseEntity<CampaignResponseDTO> updateCampaign(@PathVariable Long id, @Valid @RequestBody CampaignRequestDTO request) {
        return ResponseEntity.ok(campaignService.updateCampaign(id, request));
    }

    /**
     * Deletes a campaign from the system by its unique identifier.
     *
     * @param id the unique identifier of the campaign to delete
     * @return a ResponseEntity with HTTP status 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCampaign(@PathVariable Long id) {
        campaignService.deleteCampaign(id);
        return ResponseEntity.noContent().build();
    }


    /**
     * Searches for campaigns by their start date.
     *
     * @param startDate the start date to search for in ISO date format
     * @return a ResponseEntity containing a list of campaigns matching the start date
     */
    @GetMapping("/search")
    public ResponseEntity<List<CampaignResponseDTO>> searchByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return ResponseEntity.ok(campaignService.searchByDate(startDate));
    }
}