package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationRepository
        extends JpaRepository<Reservation, UUID> {
}
