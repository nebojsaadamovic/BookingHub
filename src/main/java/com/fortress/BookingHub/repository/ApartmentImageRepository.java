package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.ApartmentImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApartmentImageRepository extends JpaRepository<ApartmentImage, UUID> {
    long countByApartmentUnitId(UUID apartmentId);
}
