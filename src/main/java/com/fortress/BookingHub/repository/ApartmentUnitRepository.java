package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.ApartmentUnit;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ApartmentUnitRepository
        extends JpaRepository<ApartmentUnit, UUID> {


    @Query("SELECT DISTINCT a FROM ApartmentUnit a LEFT JOIN FETCH a.images")
    List<ApartmentUnit> findAllWithImages();

    @EntityGraph(attributePaths = {"images", "municipality"})
    @Query("""
    SELECT a
    FROM ApartmentUnit a
    WHERE (:city IS NULL OR a.municipality.name = :city)
      AND (:guests IS NULL OR a.maxGuests >= :guests)
      AND (:dateFrom IS NULL OR :dateTo IS NULL
          OR NOT EXISTS (
              SELECT d
              FROM AvailabilityDay d
              WHERE d.unitId = a.id
                AND d.date >= :dateFrom
                AND d.date < :dateTo
          )
      )
""")
   List<ApartmentUnit> searchAvailableApartments(
            @Param("city") String city,
            @Param("guests") Integer guests,
            @Param("dateFrom") LocalDate dateFrom,
            @Param("dateTo") LocalDate dateTo
    );

}