package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.dto.reservation.CreateReservationRequest;
import com.fortress.BookingHub.dto.reservation.ReservationResponse;
import com.fortress.BookingHub.entity.User;
import com.fortress.BookingHub.service.reservation.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/create")
    public ResponseEntity<ReservationResponse> create(
            @RequestBody CreateReservationRequest req,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(
                reservationService.createReservation(req, user)
        );
    }



}