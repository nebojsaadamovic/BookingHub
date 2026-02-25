package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.AvailabilityDay;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AvailabilityRepository extends JpaRepository<AvailabilityDay, Long> {

    List<AvailabilityDay> findByUnitIdAndDateBetween(UUID unitId, LocalDate start, LocalDate end);

    List<AvailabilityDay> findByUnitId(UUID unitId);

    Optional<AvailabilityDay> findByUnitIdAndDate(UUID unitId, LocalDate date);

    List<AvailabilityDay> findAllByUnitIdIn(List<UUID> unitIds);
}