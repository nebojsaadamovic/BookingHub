package com.fortress.BookingHub.dto.apartment;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ApartmentDTO(
        UUID id,
        String name,
        int maxGuests,
        BigDecimal pricePerNight,
        String city,
        List<AvailabilityDayDTO> unavailableDays,
        List<ApartmentImageDTO> images
) {}
