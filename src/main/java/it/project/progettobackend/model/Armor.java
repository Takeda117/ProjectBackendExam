package it.project.progettobackend.model;

import jakarta.persistence.*;

/**
 * Entity class representing an armor item in the D&D system.
 * <p>
 * Armor extends the base Item class with additional properties specific to armor,
 * including armor class, category, strength requirements, and stealth disadvantage.
 * </p>
 */
@Entity
@Table(name = "armors")
public class Armor extends Item {

    private int armorClass;


    private String category;
    private int strengthRequirement;

    private boolean stealthDisadvantage;

    /**
     * Default constructor for JPA.
     */
    public Armor() {}

    /**
     * Constructs an Armor with the specified properties.
     *
     * @param name the name of the armor
     * @param weight the weight of the armor in pounds
     * @param value the monetary value in gold pieces
     * @param armorClass the armor class bonus provided
     * @param category the armor category (e.g., Light, Medium, Heavy)
     * @param strengthRequirement the minimum strength required to wear the armor
     * @param stealthDisadvantage whether the armor imposes disadvantage on stealth checks
     */
    public Armor(String name, double weight, int value, int armorClass, String category, int strengthRequirement, boolean stealthDisadvantage) {
        super(name, weight, value);
        this.armorClass = armorClass;
        this.category = category;
        this.strengthRequirement = strengthRequirement;
        this.stealthDisadvantage = stealthDisadvantage;
    }


    /**
     * Gets the armor class bonus provided by this armor.
     *
     * @return the armor class
     */
    public int getArmorClass() {
        return armorClass;
    }

    /**
     * Sets the armor class bonus provided by this armor.
     *
     * @param armorClass the armor class
     */
    public void setArmorClass(int armorClass) {
        this.armorClass = armorClass;
    }

    /**
     * Gets the category of the armor.
     *
     * @return the armor category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the category of the armor.
     *
     * @param category the armor category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Gets the minimum strength required to wear this armor.
     *
     * @return the strength requirement
     */
    public int getStrengthRequirement() {
        return strengthRequirement;
    }

    /**
     * Sets the minimum strength required to wear this armor.
     *
     * @param strengthRequirement the strength requirement
     */
    public void setStrengthRequirement(int strengthRequirement) {
        this.strengthRequirement = strengthRequirement;
    }

    /**
     * Checks if this armor imposes disadvantage on stealth checks.
     *
     * @return true if stealth disadvantage applies, false otherwise
     */
    public boolean isStealthDisadvantage() {
        return stealthDisadvantage;
    }

    /**
     * Sets whether this armor imposes disadvantage on stealth checks.
     *
     * @param stealthDisadvantage true if stealth disadvantage applies, false otherwise
     */
    public void setStealthDisadvantage(boolean stealthDisadvantage) {
        this.stealthDisadvantage = stealthDisadvantage;
    }
}