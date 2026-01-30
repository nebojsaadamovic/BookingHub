package com.fortress.BookingHub.controller;

import com.fortress.BookingHub.dto.calendar.CalendarDayDTO;
import com.fortress.BookingHub.service.calendar.CalendarService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/calendar")
@RequiredArgsConstructor
public class CalendarController {

    @Autowired
    private CalendarService calendarService;

    //  GET /api/calendar/3fa85f64-5717-4562-b3fc-2c963f66af88?year=2026&month=1
    @GetMapping("/{unitId}")
    public List<CalendarDayDTO> getMonthCalendar(
            @PathVariable UUID unitId,
            @RequestParam int year,
            @RequestParam int month
    ) {
        return calendarService.getMonthCalendar(unitId, year, month);
    }

}
