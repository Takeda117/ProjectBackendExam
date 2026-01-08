package it.project.progettobackend.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate; // <--- Import per la data
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Entity class representing a user in the D&D application.
 * <p>
 * This class implements Spring Security's UserDetails interface to provide
 * authentication and authorization functionality. Users can have different roles
 * (PLAYER, DM, ADMIN) that determine their permissions within the system.
 * </p>
 * <p>
 * Users have basic profile information (name, email, password) as well as optional
 * extended profile data (gender, birth date, country, profile image). The password
 * is encrypted using BCrypt before storage.
 * </p>
 */
@Entity
@Table(name = "app_users")
public class AppUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String firstName;
    private String lastName;
    private String profileImageUrl;


    private String gender;
    private LocalDate birthDate;
    private String residencyCountry;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    /**
     * Instantiates a new App user.
     */
    public AppUser() {}

    /**
     * Instantiates a new App user.
     *
     * @param email     the email
     * @param password  the password
     * @param firstName the first name
     * @param lastName  the last name
     * @param role      the role
     */

    public AppUser(String email, String password, String firstName, String lastName, Role role) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (role == null) return Collections.emptyList();
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() { return email; }
    @Override
    public String getPassword() { return password; }
    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }


    /**
     * Gets id.
     *
     * @return the id
     */
    public Long getId() { return id; }

    /**
     * Sets id.
     *
     * @param id the id
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Sets the user's email address.
     *
     * @param email the email address
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Sets the user's password.
     *
     * @param password the encrypted password
     */
    public void setPassword(String password) { this.password = password; }

    /**
     * Gets the user's first name.
     *
     * @return the first name
     */
    public String getFirstName() { return firstName; }

    /**
     * Sets the user's first name.
     *
     * @param firstName the first name
     */
    public void setFirstName(String firstName) { this.firstName = firstName; }

    /**
     * Gets the user's last name.
     *
     * @return the last name
     */
    public String getLastName() { return lastName; }

    /**
     * Sets the user's last name.
     *
     * @param lastName the last name
     */
    public void setLastName(String lastName) { this.lastName = lastName; }

    /**
     * Gets the URL of the user's profile image.
     *
     * @return the profile image URL
     */
    public String getProfileImageUrl() { return profileImageUrl; }

    /**
     * Sets the URL of the user's profile image.
     *
     * @param profileImageUrl the profile image URL
     */
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    /**
     * Gets the user's role in the system.
     *
     * @return the user role
     */
    public Role getRole() { return role; }

    /**
     * Sets the user's role in the system.
     *
     * @param role the user role
     */
    public void setRole(Role role) { this.role = role; }


    /**
     * Gets the user's gender.
     *
     * @return the gender
     */
    public String getGender() { return gender; }

    /**
     * Sets the user's gender.
     *
     * @param gender the gender
     */
    public void setGender(String gender) { this.gender = gender; }

    /**
     * Gets the user's birth date.
     *
     * @return the birth date
     */
    public LocalDate getBirthDate() { return birthDate; }

    /**
     * Sets the user's birth date.
     *
     * @param birthDate the birth date
     */
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    /**
     * Gets the user's country of residence.
     *
     * @return the country of residence
     */
    public String getResidencyCountry() { return residencyCountry; }

    /**
     * Sets the user's country of residence.
     *
     * @param residencyCountry the country of residence
     */
    public void setResidencyCountry(String residencyCountry) { this.residencyCountry = residencyCountry; }
}