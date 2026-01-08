package it.project.progettobackend.model;

import jakarta.persistence.*;
import java.util.List;

/**
 * Entity class representing a D&D spell in the system.
 * <p>
 * Spells can be learned by multiple characters through a many-to-many relationship.
 * Each spell has properties such as name, description, level, school of magic, and casting time.
 * </p>
 */
@Entity
public class Spell {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer level;


    private String school;
    private String castingTime;

    @ManyToMany(mappedBy = "spells")
    private List<Character> characters;

    /**
     * Default constructor for JPA.
     */
    public Spell() {}


    /**
     * Constructs a Spell with the specified properties.
     *
     * @param name the spell name
     * @param description the spell description
     * @param level the spell level (0-9, where 0 is a cantrip)
     * @param school the school of magic (e.g., Evocation, Abjuration)
     * @param castingTime the time required to cast the spell
     */
    public Spell(String name, String description, int level, String school, String castingTime) {
        this.name = name;
        this.description = description;
        this.level = level;
        this.school = school;
        this.castingTime = castingTime;
    }


    /**
     * Gets the unique identifier of the spell.
     *
     * @return the spell ID
     */
    public Long getId() { return id; }

    /**
     * Sets the unique identifier of the spell.
     *
     * @param id the spell ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Gets the spell name.
     *
     * @return the spell name
     */
    public String getName() { return name; }

    /**
     * Sets the spell name.
     *
     * @param name the spell name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Gets the spell description.
     *
     * @return the spell description
     */
    public String getDescription() { return description; }

    /**
     * Sets the spell description.
     *
     * @param description the spell description
     */
    public void setDescription(String description) { this.description = description; }

    /**
     * Gets the spell level.
     *
     * @return the spell level (0-9)
     */
    public Integer getLevel() { return level; }

    /**
     * Sets the spell level.
     *
     * @param level the spell level (0-9)
     */
    public void setLevel(Integer level) { this.level = level; }

    /**
     * Gets the school of magic for this spell.
     *
     * @return the school of magic
     */
    public String getSchool() { return school; }

    /**
     * Sets the school of magic for this spell.
     *
     * @param school the school of magic
     */
    public void setSchool(String school) { this.school = school; }

    /**
     * Gets the casting time for this spell.
     *
     * @return the casting time
     */
    public String getCastingTime() { return castingTime; }

    /**
     * Sets the casting time for this spell.
     *
     * @param castingTime the casting time
     */
    public void setCastingTime(String castingTime) { this.castingTime = castingTime; }

    /**
     * Gets the list of characters who know this spell.
     *
     * @return the list of characters
     */
    public List<Character> getCharacters() { return characters; }

    /**
     * Sets the list of characters who know this spell.
     *
     * @param characters the list of characters
     */
    public void setCharacters(List<Character> characters) { this.characters = characters; }
}