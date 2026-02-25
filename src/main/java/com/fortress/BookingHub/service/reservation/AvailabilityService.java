package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.entity.AvailabilityDay;
import com.fortress.BookingHub.entity.enumpackage.AvailabilityStatus;
import com.fortress.BookingHub.repository.AvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

//Ovo ti sprečava overbooking.
@Service
public class AvailabilityService {

    @Autowired
    private AvailabilityRepository availabilityRepository;

    public void checkAvailability(UUID unitId, LocalDate from, LocalDate to) {
        List<AvailabilityDay> days =
                availabilityRepository.findByUnitIdAndDateBetween(unitId, from, to.minusDays(1));

        for (AvailabilityDay day : days) {
            if (day.getStatus() != AvailabilityStatus.FREE) {  // proveriti da li treba null
                throw new RuntimeException("Datum " + day.getDate() + " nije slobodan");
            }
        }
    }

    public void bookDates(UUID unitId, LocalDate from, LocalDate to) {
        LocalDate date = from;

        while (date.isBefore(to)) {
            AvailabilityDay day = availabilityRepository
                    .findByUnitIdAndDate(unitId, date)
                    .orElse(new AvailabilityDay(unitId, date, AvailabilityStatus.FREE));

            day.setStatus(AvailabilityStatus.BOOKED_INTERNAL);
            availabilityRepository.save(day);

            date = date.plusDays(1);
        }
    }

    public void blockExternalDates(UUID unitId, LocalDate from, LocalDate to) {
        LocalDate date = from;

        while (date.isBefore(to)) {
            AvailabilityDay day = availabilityRepository
                    .findByUnitIdAndDate(unitId, date)
                    .orElse(new AvailabilityDay(unitId, date, AvailabilityStatus.FREE));

            if (day.getStatus() != AvailabilityStatus.BOOKED_INTERNAL) {
                day.setStatus(AvailabilityStatus.BLOCKED_EXTERNAL);
                availabilityRepository.save(day);
            }

            date = date.plusDays(1);
        }
    }
}

