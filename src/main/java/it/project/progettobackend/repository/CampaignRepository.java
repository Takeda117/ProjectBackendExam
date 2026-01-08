package it.project.progettobackend.repository;

import it.project.progettobackend.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Campaign entity database operations.
 * <p>
 * Extends JpaRepository to provide standard CRUD operations and includes
 * custom queries for campaign-specific searches.
 * </p>
 */
@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {


    /**
     * Finds all campaigns starting on or after the specified date.
     *
     * @param startDate the minimum start date to filter by
     * @return a list of campaigns starting on or after the given date
     */
    @Query("SELECT c FROM Campaign c WHERE c.startDate >= :startDate")
    List<Campaign> findStartingAfter(@Param("startDate") LocalDate startDate);
}