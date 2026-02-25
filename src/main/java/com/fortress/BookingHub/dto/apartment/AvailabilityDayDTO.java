package com.fortress.BookingHub.dto.apartment;

import java.time.LocalDate;

public record AvailabilityDayDTO(
        LocalDate date,
        String status
) {}
