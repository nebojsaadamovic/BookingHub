package com.fortress.BookingHub.entity;

import com.fortress.BookingHub.entity.enumpackage.SyncProvider;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class ChannelSync {

    @Id
    private UUID id;

    @ManyToOne
    private ApartmentUnit unit;

    @Enumerated(EnumType.STRING)
    private SyncProvider provider; // AIRBNB, BOOKING

    private String externalListingId; // ID listinga na Booking/Airbnb
    private String icalUrl;           // link ka iCal feed
    private LocalDate lastSync;       // zadnji put sinhronizovano

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ApartmentUnit getUnit() {
        return unit;
    }

    public void setUnit(ApartmentUnit unit) {
        this.unit = unit;
    }

    public SyncProvider getProvider() {
        return provider;
    }

    public void setProvider(SyncProvider provider) {
        this.provider = provider;
    }

    public String getExternalListingId() {
        return externalListingId;
    }

    public void setExternalListingId(String externalListingId) {
        this.externalListingId = externalListingId;
    }

    public String getIcalUrl() {
        return icalUrl;
    }

    public void setIcalUrl(String icalUrl) {
        this.icalUrl = icalUrl;
    }

    public LocalDate getLastSync() {
        return lastSync;
    }

    public void setLastSync(LocalDate lastSync) {
        this.lastSync = lastSync;
    }
}
