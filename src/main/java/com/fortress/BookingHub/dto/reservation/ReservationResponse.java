package com.fortress.BookingHub.dto.reservation;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.entity.Reservation;
import com.fortress.BookingHub.entity.enumpackage.ReservationStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class ReservationResponse {
    private UUID reservationId;
    private ApartmentUnit apartmentUnitId;
    private LocalDate startDate;
    private  LocalDate endDate;
    private BigDecimal totalPrice;
    private ReservationStatus status;

    public static ReservationResponse from(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getApartmentUnit(),
                r.getStartDate(),
                r.getEndDate(),
                r.getTotalPrice(),
                r.getStatus()
        );
    }



    public UUID getReservationId() {
        return reservationId;
    }

    public ApartmentUnit getApartmentUnitId() {
        return apartmentUnitId;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public ReservationResponse(UUID reservationId, ApartmentUnit apartmentUnitId, LocalDate startDate, LocalDate endDate, BigDecimal totalPrice, ReservationStatus status) {
        this.reservationId = reservationId;
        this.apartmentUnitId = apartmentUnitId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }
}
