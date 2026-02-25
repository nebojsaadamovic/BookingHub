package com.fortress.BookingHub.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fortress.BookingHub.entity.enumpackage.ReservationStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalPrice;
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    @ManyToOne
    @JoinColumn(name = "apartment_unit_id")
    @JsonBackReference
    private ApartmentUnit apartmentUnit; // <--- ovo je ključ

    // Novi atribut: trenutak kreiranja rezervacije
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getFromDate() {
        return startDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.startDate = fromDate;
    }

    public LocalDate getToDate() {
        return endDate;
    }

    public void setToDate(LocalDate toDate) {
        this.endDate = toDate;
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public ApartmentUnit getApartmentUnit() {
        return apartmentUnit;
    }

    public void setApartmentUnit(ApartmentUnit apartmentUnit) {
        this.apartmentUnit = apartmentUnit;
    }


    // 👇 Hibernate zahtjeva ovo
    public Reservation() {
    }

    public Reservation(UUID id, User user, LocalDate startDate, LocalDate endDate, BigDecimal totalPrice, ReservationStatus status, ApartmentUnit apartmentUnit) {
        this.id = id;
        this.user = user;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.apartmentUnit = apartmentUnit;
    }
}

