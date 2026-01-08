package it.project.progettobackend.model;

import jakarta.persistence.*;

/**
 * Entity class representing a generic item in the D&D system.
 * <p>
 * This class serves as the base entity for all items in the game. It uses
 * JPA's JOINED inheritance strategy, allowing specialized item types (like
 * Weapon and Armor) to extend this class with additional properties.
 * </p>
 */
@Entity
@Table(name= "items")
@Inheritance(strategy = InheritanceType.JOINED)
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double weight;
    private int value;

    /**
     * Default constructor for JPA.
     */
    public Item(){}

    /**
     * Constructs an Item with the specified properties.
     *
     * @param name the name of the item
     * @param weight the weight of the item in pounds
     * @param value the monetary value of the item in gold pieces
     */
    public Item(String name, double weight, int value){
        this.name = name;
        this.weight = weight;
        this.value = value;
    }

    /**
     * Gets the unique identifier of the item.
     *
     * @return the item ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the item.
     *
     * @param id the item ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the name of the item.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the item.
     *
     * @param name the item name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the weight of the item.
     *
     * @return the weight in pounds
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Sets the weight of the item.
     *
     * @param weight the weight in pounds
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * Gets the monetary value of the item.
     *
     * @return the value in gold pieces
     */
    public int getValue() {
        return value;
    }

    /**
     * Sets the monetary value of the item.
     *
     * @param value the value in gold pieces
     */
    public void setValue(int value) {
        this.value = value;
    }
}
