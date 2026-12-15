package com.fortress.BookingHub.dto.apartment;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateApartmentDTO(
        String name,
        int maxGuests,
        BigDecimal pricePerNight,
        UUID municipalityId
        ) {}
