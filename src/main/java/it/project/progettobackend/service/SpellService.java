package it.project.progettobackend.service;

import it.project.progettobackend.dto.SpellRequestDTO;
import it.project.progettobackend.dto.SpellResponseDTO;
import it.project.progettobackend.dto.external.Open5eSpellResponse;
import it.project.progettobackend.model.Spell;
import it.project.progettobackend.repository.SpellRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

/**
 * The type Spell service.
 */
@Service
public class SpellService {

    private final SpellRepository spellRepository;
    private final RestTemplate restTemplate;

    /**
     * Instantiates a new Spell service.
     *
     * @param spellRepository the spell repository
     */
    public SpellService(SpellRepository spellRepository) {
        this.spellRepository = spellRepository;
        this.restTemplate = new RestTemplate();
    }


    /**
     * Create spell spell response dto.
     *
     * @param request the request
     * @return the spell response dto
     */
    public SpellResponseDTO createSpell(SpellRequestDTO request) {
        Spell spell = new Spell();
        spell.setName(request.name());


        if (request.description() == null || request.description().isBlank()) {
            fetchSpellDataFromApi(spell, request.name());
        } else {

            spell.setDescription(request.description());
            spell.setLevel(request.level() != null ? request.level() : 0);
            spell.setSchool(request.school());
            spell.setCastingTime(request.castingTime());
        }


        if (request.school() != null && !request.school().isBlank()) {
            spell.setSchool(request.school());
        }
        if (request.castingTime() != null && !request.castingTime().isBlank()) {
            spell.setCastingTime(request.castingTime());
        }

        Spell savedSpell = spellRepository.save(spell);
        return convertToDTO(savedSpell);
    }


    /**
     * Gets all spells.
     *
     * @return the all spells
     */
    public List<SpellResponseDTO> getAllSpells() {
        return spellRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    /**
     * Gets spell by id.
     *
     * @param id the id
     * @return the spell by id
     */
    public SpellResponseDTO getSpellById(Long id) {
        Spell spell = spellRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Magia non trovata con ID: " + id));
        return convertToDTO(spell);
    }


    /**
     * Delete spell.
     *
     * @param id the id
     */
    public void deleteSpell(Long id) {
        if (!spellRepository.existsById(id)) {
            throw new RuntimeException("Magia non trovata con ID: " + id);
        }
        spellRepository.deleteById(id);
    }


    private void fetchSpellDataFromApi(Spell spell, String spellName) {
        try {

            String url = "https://api.open5e.com/spells/?search=" + spellName;


            Open5eSpellResponse response = restTemplate.getForObject(url, Open5eSpellResponse.class);

            if (response != null && response.getResults() != null && !response.getResults().isEmpty()) {



                Open5eSpellResponse.SpellResult apiResult = response.getResults().stream()
                        .filter(r -> r.getName().equalsIgnoreCase(spellName))
                        .findFirst()
                        .orElse(response.getResults().get(0));


                spell.setDescription(apiResult.getDesc());
                spell.setLevel(parseLevel(apiResult.getLevel()));
                spell.setSchool(apiResult.getSchool());


                spell.setName(apiResult.getName());

                System.out.println("✅ API Open5e: Dati trovati e scaricati per " + spell.getName());
            } else {
                throw new RuntimeException("Nessuna magia trovata con il nome '" + spellName + "'. Controlla lo spelling.");
            }
        } catch (RuntimeException re) {

            throw re;
        } catch (Exception e) {
            throw new RuntimeException("Errore tecnico durante la ricerca API: " + e.getMessage());
        }
    }


    /**
     * Parses a spell level string from the Open5e API format to an integer.
     * <p>
     * Handles various formats including "Cantrip" (returns 0) and numeric strings
     * like "1st-level", "2nd-level", etc. Extracts the first digit from the string.
     * Returns 0 if parsing fails.
     * </p>
     *
     * @param levelStr the level string from the API (e.g., "Cantrip", "1st-level")
     * @return the spell level as an integer (0-9)
     */
    private int parseLevel(String levelStr) {
        if (levelStr == null) return 0;
        if (levelStr.toLowerCase().contains("cantrip")) return 0;
        try {

            char firstChar = levelStr.charAt(0);
            if (Character.isDigit(firstChar)) {
                return Character.getNumericValue(firstChar);
            }
        } catch (Exception e) {
            return 0;
        }
        return 0;
    }

    /**
     * Converts a Spell entity to a SpellResponseDTO.
     * <p>
     * Helper method that maps entity properties to DTO properties for API responses.
     * </p>
     *
     * @param spell the spell entity to convert
     * @return the spell as a response DTO
     */

    private SpellResponseDTO convertToDTO(Spell spell) {
        return new SpellResponseDTO(
                spell.getId(),
                spell.getName(),
                spell.getDescription(),
                spell.getLevel(),
                spell.getSchool(),
                spell.getCastingTime()
        );
    }
}