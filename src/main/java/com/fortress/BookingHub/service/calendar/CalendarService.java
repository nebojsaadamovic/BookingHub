package com.fortress.BookingHub.service.calendar;

import com.fortress.BookingHub.dto.calendar.CalendarDayDTO;
import com.fortress.BookingHub.entity.AvailabilityDay;
import com.fortress.BookingHub.entity.enumpackage.AvailabilityStatus;
import com.fortress.BookingHub.repository.AvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class CalendarService {

    @Autowired
    private AvailabilityRepository availabilityRepository;

    public List<CalendarDayDTO> getMonthCalendar(UUID unitId, int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<AvailabilityDay> days = availabilityRepository.findByUnitIdAndDateBetween(unitId, start, end);

        // Kreiramo mapu datuma → status
        Map<LocalDate, AvailabilityStatus> statusMap = new HashMap<>();
        for (AvailabilityDay day : days) {
            statusMap.put(day.getDate(), day.getStatus());
        }

        // Generišemo sve dane mjeseca
        List<CalendarDayDTO> result = new ArrayList<>();
        LocalDate date = start;
        while (!date.isAfter(end)) {
            AvailabilityStatus status = statusMap.getOrDefault(date, AvailabilityStatus.FREE);
            result.add(new CalendarDayDTO(date, status.name()));
            date = date.plusDays(1);
        }

        return result;
    }
}
