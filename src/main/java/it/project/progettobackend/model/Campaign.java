package it.project.progettobackend.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import java.time.LocalDate; // <--- Importante

/**
 * Entity class representing a D&D campaign in the system.
 * <p>
 * A campaign is a collection of adventures with a title, description, and start date.
 * Multiple characters can be associated with a single campaign.
 * </p>
 */
@Entity
@Table(name = "campaigns")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private LocalDate startDate;

    @OneToMany(mappedBy = "campaign")
    @JsonIgnore
    private List<Character> characters;


    /**
     * Default constructor for JPA.
     */
    public Campaign() {}

    /**
     * Constructs a Campaign with the specified properties.
     *
     * @param title the campaign title
     * @param description the campaign description
     * @param startDate the date when the campaign starts
     */
    public Campaign(String title, String description, LocalDate startDate) {
        this.title = title;
        this.description = description;
        this.startDate = startDate;
    }


    /**
     * Gets the unique identifier of the campaign.
     *
     * @return the campaign ID
     */
    public Long getId() { return id; }

    /**
     * Sets the unique identifier of the campaign.
     *
     * @param id the campaign ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Gets the campaign title.
     *
     * @return the campaign title
     */
    public String getTitle() { return title; }

    /**
     * Sets the campaign title.
     *
     * @param title the campaign title
     */
    public void setTitle(String title) { this.title = title; }

    /**
     * Gets the campaign description.
     *
     * @return the campaign description
     */
    public String getDescription() { return description; }

    /**
     * Sets the campaign description.
     *
     * @param description the campaign description
     */
    public void setDescription(String description) { this.description = description; }

    /**
     * Gets the campaign start date.
     *
     * @return the start date
     */
    public LocalDate getStartDate() { return startDate; }

    /**
     * Sets the campaign start date.
     *
     * @param startDate the start date
     */
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    /**
     * Gets the list of characters in this campaign.
     *
     * @return the list of characters
     */
    public List<Character> getCharacters() { return characters; }

    /**
     * Sets the list of characters in this campaign.
     *
     * @param characters the list of characters
     */
    public void setCharacters(List<Character> characters) { this.characters = characters; }
}