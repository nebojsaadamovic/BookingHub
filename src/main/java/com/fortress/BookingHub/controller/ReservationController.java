package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.commons.CustomExceptions;
import com.fortress.BookingHub.dto.reservation.CreateReservationRequest;
import com.fortress.BookingHub.dto.reservation.ReservationResponse;
import com.fortress.BookingHub.entity.MyUserDetails;
import com.fortress.BookingHub.entity.User;
import com.fortress.BookingHub.service.reservation.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody CreateReservationRequest req,
                                    @AuthenticationPrincipal MyUserDetails userDetails) {
        User user = userDetails.getUser();
        try {
            ReservationResponse res = reservationService.createReservation(req, user);
            return ResponseEntity.ok(res);
        } catch (CustomExceptions.AvailabilityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        } catch (CustomExceptions.PaymentException e) {
            return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED)
                    .body(Map.of("error", e.getMessage()));
        }
    }


}