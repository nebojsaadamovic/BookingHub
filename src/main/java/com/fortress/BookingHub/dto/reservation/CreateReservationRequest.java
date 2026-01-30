package com.fortress.BookingHub.dto.reservation;

import java.time.LocalDate;
import java.util.UUID;

public class CreateReservationRequest {
    UUID unitId;
    LocalDate fromDate;
    LocalDate toDate;
    String cardToken; // opciono (ako ima sačuvanu karticu)

    public UUID getUnitId() {
        return unitId;
    }

    public void setUnitId(UUID unitId) {
        this.unitId = unitId;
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

    public String getCardToken() {
        return cardToken;
    }

    public void setCardToken(String cardToken) {
        this.cardToken = cardToken;
    }
}
