package com.fortress.BookingHub.dto.apartment;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ApartmentWithImagesDTO(
        UUID id,
        String name,
        int maxGuests,
        BigDecimal pricePerNight,
        List<String>images
) {}
