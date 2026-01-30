package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.ApartmentUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApartmentUnitRepository
        extends JpaRepository<ApartmentUnit, UUID> {

}
