package com.fortress.BookingHub.entity;

import com.fortress.BookingHub.entity.enumpackage.ReservationStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    private UUID id;
    @Column(nullable = false)
    private UUID unitId;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private User guest;
    private LocalDate fromDate;
    private LocalDate toDate;
    private BigDecimal totalPrice;
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUnitId() {
        return unitId;
    }

    public void setUnitId(UUID unitId) {
        this.unitId = unitId;
    }

    public User getGuest() {
        return guest;
    }

    public void setGuest(User guest) {
        this.guest = guest;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Reservation(UUID id, UUID unitId, User guest, LocalDate fromDate, LocalDate toDate, BigDecimal totalPrice, ReservationStatus status) {
        this.id = id;
        this.unitId = unitId;
        this.guest = guest;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // 👇 Hibernate zahtjeva ovo
    public Reservation() {
    }
}

