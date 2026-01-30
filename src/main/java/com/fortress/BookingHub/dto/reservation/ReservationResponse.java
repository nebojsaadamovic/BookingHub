package com.fortress.BookingHub.dto.reservation;
import com.fortress.BookingHub.entity.Reservation;
import com.fortress.BookingHub.entity.enumpackage.ReservationStatus;
import java.math.BigDecimal;
import java.util.UUID;

public class ReservationResponse {

    private UUID reservationId;
    private BigDecimal totalPrice;
    private ReservationStatus status;

    public static ReservationResponse from(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getTotalPrice(),
                r.getStatus()
        );
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public ReservationResponse(UUID reservationId, BigDecimal totalPrice, ReservationStatus status) {
        this.reservationId = reservationId;
        this.totalPrice = totalPrice;
        this.status = status;
    }
}
