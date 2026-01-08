package it.project.progettobackend.model;

/**
 * Enum representing the possible roles a user can have in the D&D application.
 * <p>
 * The role determines the user's permissions and access level within the system.
 * </p>
 */
public enum Role {
    /**
     * Player role - standard user who can create and manage their own characters.
     */
    PLAYER,
    /**
     * Dungeon Master role - can create and manage campaigns and has additional privileges.
     */
    DM,
    /**
     * Administrator role - has full access to all system features and data.
     */
    ADMIN
}