package com.fortress.BookingHub.dto.icalsync;

import java.util.UUID;

public class AddChannelSyncRequest {
    private UUID unitId;
    private String icalUrl;
    private String provider; // "AIRBNB" ili "BOOKING"

    public UUID getUnitId() {
        return unitId;
    }

    public void setUnitId(UUID unitId) {
        this.unitId = unitId;
    }

    public String getIcalUrl() {
        return icalUrl;
    }

    public void setIcalUrl(String icalUrl) {
        this.icalUrl = icalUrl;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }
}
