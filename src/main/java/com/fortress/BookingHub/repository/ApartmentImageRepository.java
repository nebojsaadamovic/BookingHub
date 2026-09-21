package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.ApartmentImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ApartmentImageRepository extends JpaRepository<ApartmentImage, UUID> {

    long countByApartmentUnitId(UUID apartmentId);

    // pronalazi glavnu sliku po apartmentUnitId
    Optional<ApartmentImage> findByApartmentUnitIdAndMainImgTrue(UUID apartmentUnitId);
}
