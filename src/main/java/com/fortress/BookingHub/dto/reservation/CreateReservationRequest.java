package com.fortress.BookingHub.dto.reservation;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class CreateReservationRequest {
    private UUID unitId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Optional<String> cardToken = Optional.empty();// opciono (ako ima sačuvanu karticu)

    public Optional<String> getCardToken() {
        return cardToken;
    }

    public void setCardToken(Optional<String> cardToken) {
        this.cardToken = cardToken;
    }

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

}
