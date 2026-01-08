package it.project.progettobackend.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entity class representing a D&D character in the system.
 * <p>
 * Characters are the player avatars in D&D campaigns. Each character has basic attributes
 * such as name, race, class, level, and strength. Characters can be associated with a campaign,
 * own a user, possess an inventory of items, and know various spells.
 * </p>
 * <p>
 * The character uses many-to-many relationships for items (inventory) and spells,
 * allowing multiple characters to share the same items and spells. It also has
 * many-to-one relationships with Campaign and AppUser.
 * </p>
 */
@Entity
@Table(name = "characters")
public class Character {

    @ManyToMany
    @JoinTable(
            name = "character_spells",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "spell_id")
    )
    private List<Spell> spells = new ArrayList<>(); // Inizializzala vuota per evitare NullPointer

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore // Evita loop infiniti o di mostrare la password dell'utente nel JSON del personaggio
    private AppUser user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String race;
    private String dndClass;
    private int level;
    private int strength;

    @ManyToOne
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;



    @ManyToMany
    @JoinTable(
            name = "character_items",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private Set<Item> inventory = new HashSet<>();


    /**
     * Instantiates a new Character.
     */
    public Character() {}


    /**
     * Instantiates a new Character.
     *
     * @param name     the name
     * @param race     the race
     * @param dndClass the dnd class
     * @param level    the level
     * @param strength the strength
     */
    public Character(String name, String race, String dndClass, int level, int strength) {
        this.name = name;
        this.race = race;
        this.dndClass = dndClass;
        this.level = level;
        this.strength = strength;
    }


    /**
     * Gets the unique identifier of the character.
     *
     * @return the character ID
     */
    public Long getId() { return id; }

    /**
     * Sets the unique identifier of the character.
     *
     * @param id the character ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Gets the character's name.
     *
     * @return the character name
     */
    public String getName() { return name; }

    /**
     * Sets the character's name.
     *
     * @param name the character name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Gets the character's race.
     *
     * @return the character race
     */
    public String getRace() { return race; }

    /**
     * Sets the character's race.
     *
     * @param race the character race
     */
    public void setRace(String race) { this.race = race; }

    /**
     * Gets the character's D&D class.
     *
     * @return the D&D class
     */
    public String getDndClass() { return dndClass; }

    /**
     * Sets the character's D&D class.
     *
     * @param dndClass the D&D class
     */
    public void setDndClass(String dndClass) { this.dndClass = dndClass; }

    /**
     * Gets the character's level.
     *
     * @return the character level
     */
    public int getLevel() { return level; }

    /**
     * Sets the character's level.
     *
     * @param level the character level
     */
    public void setLevel(int level) { this.level = level; }

    /**
     * Gets the character's strength stat.
     *
     * @return the strength value
     */
    public int getStrength() { return strength; }

    /**
     * Sets the character's strength stat.
     *
     * @param strength the strength value
     */
    public void setStrength(int strength) { this.strength = strength; }

    /**
     * Gets the list of spells known by the character.
     *
     * @return the list of spells
     */
    public List<Spell> getSpells() { return spells; }

    /**
     * Sets the list of spells known by the character.
     *
     * @param spells the list of spells
     */
    public void setSpells(List<Spell> spells) { this.spells = spells; }


    /**
     * Gets the character's inventory of items.
     *
     * @return the set of items in inventory
     */
    public Set<Item> getInventory() { return inventory; }

    /**
     * Sets the character's inventory of items.
     *
     * @param inventory the set of items
     */
    public void setInventory(Set<Item> inventory) { this.inventory = inventory; }

    /**
     * Gets the campaign this character belongs to.
     *
     * @return the campaign
     */
    public Campaign getCampaign() {
        return campaign;
    }

    /**
     * Sets the campaign this character belongs to.
     *
     * @param campaign the campaign
     */
    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    /**
     * Gets the user who owns this character.
     *
     * @return the owning user
     */
    public AppUser getUser() { return user; }

    /**
     * Sets the user who owns this character.
     *
     * @param user the owning user
     */
    public void setUser(AppUser user) { this.user = user; }


    /**
     * Adds an item to the character's inventory.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        this.inventory.add(item);
    }
}

