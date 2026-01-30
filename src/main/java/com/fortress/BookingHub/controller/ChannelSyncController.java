package com.fortress.BookingHub.controller;


import com.fortress.BookingHub.dto.icalsync.AddChannelSyncRequest;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.entity.AvailabilityDay;
import com.fortress.BookingHub.entity.ChannelSync;
import com.fortress.BookingHub.entity.enumpackage.AvailabilityStatus;
import com.fortress.BookingHub.entity.enumpackage.SyncProvider;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.repository.AvailabilityRepository;
import com.fortress.BookingHub.repository.ChannelSyncRepository;
import com.fortress.BookingHub.service.icalsync.ICalSyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/channel-sync")
@RequiredArgsConstructor
public class ChannelSyncController {

    @Autowired
    private ChannelSyncRepository syncRepo;

    @Autowired
    private ApartmentUnitRepository apartRepo;

    @Autowired
    private ICalSyncService iCalSyncService;

    @Autowired
    private AvailabilityRepository availabilityRepository;


    @Autowired
    private ApartmentUnitRepository apartmentUnitRepository;


    @PostMapping
    public ResponseEntity<String> addChannel(@RequestBody AddChannelSyncRequest req) {
        ChannelSync sync = new ChannelSync();
        sync.setId(UUID.randomUUID());
        ApartmentUnit unit = apartRepo.findById(req.getUnitId())
                .orElseThrow(() -> new RuntimeException("ApartmentUnit not found"));
        sync.setUnit(unit); // samo stub reference
        sync.setIcalUrl(req.getIcalUrl());
        sync.setProvider(SyncProvider.valueOf(req.getProvider().toUpperCase()));
        sync.setLastSync(LocalDate.now()); //.minusDays(1));

        syncRepo.save(sync);

        return ResponseEntity.ok("iCal feed added successfully!");
        // Ovo omogućava hostu da poveže svoj Airbnb ili Booking listing.
    }

    @PostMapping("/sync-now")  // manuelni import sa provajdera booking ili arbnb
    public void manualSync() {

        System.out.println("kliknutooooooo");
        iCalSyncService.syncAllCalendars();
    }


    @GetMapping("/ical-export/{unitId}") // automatski export ical na provajdere booking ili arbnb  , oov je url za provajdere gdje treba da nalijepim
    public ResponseEntity<String> exportCalendar(@PathVariable UUID unitId) {

        System.out.println(unitId);
        ApartmentUnit unit = apartmentUnitRepository
                .findById(unitId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        System.out.println("broj apartmana");
        System.out.println(unit.getId());
        System.out.println(unit.getPricePerNight());

        List<AvailabilityDay> days =
                availabilityRepository.findByUnitId(unitId);

        StringBuilder ics = new StringBuilder();
        ics.append("BEGIN:VCALENDAR\n");
        ics.append("VERSION:2.0\n");
        ics.append("PRODID:-//BookingHub//EN\n");

        for (AvailabilityDay day : days) {

            AvailabilityStatus status = day.getStatus();

            // 👇 E OVO MJESTO
            if (status == AvailabilityStatus.BOOKED_INTERNAL
                    || status == AvailabilityStatus.BLOCKED_EXTERNAL) {

                ics.append("BEGIN:VEVENT\n");
                ics.append("UID:")
                        .append(unitId).append("-")
                        .append(day.getDate()).append("\n");

                ics.append("DTSTART;VALUE=DATE:")
                        .append(day.getDate().format(DateTimeFormatter.BASIC_ISO_DATE))
                        .append("\n");

                ics.append("DTEND;VALUE=DATE:")
                        .append(day.getDate().plusDays(1)
                                .format(DateTimeFormatter.BASIC_ISO_DATE))
                        .append("\n");

                ics.append("SUMMARY:BLOCKED\n");
                ics.append("END:VEVENT\n");
            }
        }

        ics.append("END:VCALENDAR");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "text/calendar")
                .body(ics.toString());

    }

    @GetMapping("/ical-view/{unitId}")
    public ResponseEntity<String> viewCalendar(@PathVariable UUID unitId) {

        ApartmentUnit unit = apartmentUnitRepository
                .findById(unitId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        List<AvailabilityDay> days = availabilityRepository.findByUnitId(unitId);

        // Pravimo HTML tabelu
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html lang='en'><head><meta charset='UTF-8'><title>iCal View</title>");
        html.append("<style>table {border-collapse: collapse;} td, th {border:1px solid #ccc; padding:5px;} .blocked {background-color:#f88;}</style>");
        html.append("</head><body>");
        html.append("<h2>Calendar for Apartment ").append(unit.getId()).append("</h2>");
        html.append("<table>");
        html.append("<tr><th>Date</th><th>Status</th></tr>");

        for (AvailabilityDay day : days) {
            AvailabilityStatus status = day.getStatus();
            html.append("<tr");
            if (status == AvailabilityStatus.BOOKED_INTERNAL || status == AvailabilityStatus.BLOCKED_EXTERNAL) {
                html.append(" class='blocked'");
            }
            html.append(">");
            html.append("<td>").append(day.getDate()).append("</td>");
            html.append("<td>").append(status).append("</td>");
            html.append("</tr>");
        }

        html.append("</table>");
        html.append("</body></html>");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "text/html")
                .body(html.toString());
    }


}
