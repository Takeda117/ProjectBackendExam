package it.project.progettobackend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Entity class representing a weapon item in the D&D system.
 * <p>
 * Weapon extends the base Item class with additional properties specific to weapons,
 * including damage dice, damage type, and range.
 * </p>
 */
@Entity
@Table(name = "weapons")
public class Weapon extends Item {
    private String damageDice;
    private String damageType;
    private int range;

    /**
     * Default constructor for JPA.
     */
    public Weapon(){}

    /**
     * Constructs a Weapon with the specified properties.
     *
     * @param name the name of the weapon
     * @param weight the weight of the weapon in pounds
     * @param value the monetary value in gold pieces
     * @param damageDice the damage dice notation (e.g., "1d8", "2d6")
     * @param damageType the type of damage (e.g., Slashing, Piercing, Bludgeoning)
     * @param range the range of the weapon in feet
     */
    public Weapon(String name, double weight, int value, String damageDice, String damageType, int range){
        super(name, weight, value);
        this.damageDice = damageDice;
        this.damageType = damageType;
        this.range = range;
    }

    /**
     * Gets the damage dice notation for this weapon.
     *
     * @return the damage dice (e.g., "1d8")
     */
    public String getDamageDice() {
        return damageDice;
    }

    /**
     * Sets the damage dice notation for this weapon.
     *
     * @param damageDice the damage dice
     */
    public void setDamageDice(String damageDice) {
        this.damageDice = damageDice;
    }

    /**
     * Gets the type of damage dealt by this weapon.
     *
     * @return the damage type
     */
    public String getDamageType() {
        return damageType;
    }

    /**
     * Sets the type of damage dealt by this weapon.
     *
     * @param damageType the damage type
     */
    public void setDamageType(String damageType) {
        this.damageType = damageType;
    }

    /**
     * Gets the range of the weapon in feet.
     *
     * @return the range
     */
    public int getRange() {
        return range;
    }

    /**
     * Sets the range of the weapon in feet.
     *
     * @param range the range
     */
    public void setRange(int range) {
        this.range = range;
    }
}
