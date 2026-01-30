package com.fortress.BookingHub.service.icalsync;

import com.fortress.BookingHub.entity.ChannelSync;
import com.fortress.BookingHub.repository.ChannelSyncRepository;
import com.fortress.BookingHub.service.reservation.AvailabilityService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.Component;
import net.fortuna.ical4j.model.property.DtStart;
import net.fortuna.ical4j.model.property.DtEnd;
import net.fortuna.ical4j.model.Property;

import java.io.InputStream;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ICalSyncService {

    @Autowired
    private AvailabilityService availabilityService;

    @Autowired
    private ChannelSyncRepository channelSyncRepo;


    @Scheduled(fixedRate = 3600000) // svaki sat
    public void syncAllCalendars() {
        System.out.println("⏰ iCal sync running at " + LocalDateTime.now());
        List<ChannelSync> all = channelSyncRepo.findAll();
        for(ChannelSync sync : all) {
            try {
                syncCalendar(sync);
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void syncCalendar(ChannelSync sync) {
        try (InputStream in = new URL(sync.getIcalUrl()).openStream()) {
            CalendarBuilder builder = new CalendarBuilder();
            Calendar calendar = builder.build(in);

            for (Component event : calendar.getComponents(Component.VEVENT)) {

                Optional<DtStart> startProp = event.getProperty(Property.DTSTART)
                        .map(p -> (DtStart)p);
                Optional<DtEnd> endProp = event.getProperty(Property.DTEND)
                        .map(p -> (DtEnd)p);

                if (startProp.isPresent() && endProp.isPresent()) {
                    LocalDate from = LocalDate.from(startProp.get().getDate());
                    LocalDate to   = LocalDate.from(endProp.get().getDate());

                    availabilityService.blockExternalDates(sync.getUnit().getId(), from, to);
                }
            }

            sync.setLastSync(LocalDate.now());
            channelSyncRepo.save(sync);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
