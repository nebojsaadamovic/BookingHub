package com.fortress.BookingHub.dto.calendar;

import java.time.LocalDate;

public class CalendarDayDTO {
    private LocalDate date;
    private String status;  // FREE, BOOKED_INTERNAL, BLOCKED_EXTERNAL

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CalendarDayDTO(LocalDate date, String status) {
        this.date = date;
        this.status = status;
    }

    public CalendarDayDTO() {
    }
}
