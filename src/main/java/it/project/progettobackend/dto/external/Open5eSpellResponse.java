package it.project.progettobackend.dto.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * Data Transfer Object for Open5e API spell search responses.
 * <p>
 * This class maps the JSON response from the Open5e API when searching for D&D spells.
 * The API returns a list of spell results that match the search criteria. Unknown
 * properties are ignored to maintain compatibility with API changes.
 * </p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Open5eSpellResponse {
    private List<SpellResult> results;

    /**
     * Gets the list of spell results from the API response.
     *
     * @return the list of spell results
     */
    public List<SpellResult> getResults() { return results; }

    /**
     * Sets the list of spell results.
     *
     * @param results the list of spell results
     */
    public void setResults(List<SpellResult> results) { this.results = results; }

    /**
     * Represents an individual spell result from the Open5e API.
     * <p>
     * Contains basic spell information including name, description, level, and school
     * of magic. Unknown properties are ignored to maintain API compatibility.
     * </p>
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SpellResult {
        private String name;
        private String desc;
        private String level;
        private String school;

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
        public String getDesc() { return desc; }

        /**
         * Sets the spell description.
         *
         * @param desc the spell description
         */
        public void setDesc(String desc) { this.desc = desc; }

        /**
         * Gets the spell level as a string (e.g., "Cantrip", "1st-level").
         *
         * @return the spell level
         */
        public String getLevel() { return level; }

        /**
         * Sets the spell level.
         *
         * @param level the spell level
         */
        public void setLevel(String level) { this.level = level; }

        /**
         * Gets the school of magic.
         *
         * @return the school of magic
         */
        public String getSchool() { return school; }

        /**
         * Sets the school of magic.
         *
         * @param school the school of magic
         */
        public void setSchool(String school) { this.school = school; }
    }
}