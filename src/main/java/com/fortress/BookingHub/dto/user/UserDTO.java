package com.fortress.BookingHub.dto.user;

public record UserDTO(
        Long id,
        String email,
        String firstName,
        String lastName
        ) {}