package com.fortress.BookingHub.entity;

import com.fortress.BookingHub.entity.enumpackage.AvailabilityStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "availability")
public class AvailabilityDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private UUID unitId;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AvailabilityStatus status;


    // Constructors
    public AvailabilityDay() {}

    public AvailabilityDay(UUID unitId, LocalDate date, AvailabilityStatus status) {
        this.unitId = unitId;
        this.date = date;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public UUID getUnitId() { return unitId; }
    public void setUnitId(UUID unitId) { this.unitId = unitId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public AvailabilityStatus getStatus() { return status; }
    public void setStatus(AvailabilityStatus status) { this.status = status; }
}
