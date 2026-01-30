package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.dto.reservation.CreateReservationRequest;
import com.fortress.BookingHub.dto.reservation.ReservationResponse;
import com.fortress.BookingHub.entity.ApartmentUnit;
import com.fortress.BookingHub.entity.ChannelSync;
import com.fortress.BookingHub.entity.Reservation;
import com.fortress.BookingHub.entity.User;
import com.fortress.BookingHub.entity.enumpackage.ReservationStatus;
import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import com.fortress.BookingHub.repository.ChannelSyncRepository;
import com.fortress.BookingHub.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    @Autowired
    private AvailabilityService availabilityService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private ReservationRepository reservationRepo;
    @Autowired
    private CommissionService commissionService;
    @Autowired
    private ApartmentUnitRepository unitRepository;
    @Autowired
    private ChannelSyncRepository syncRepo;

    public ReservationResponse createReservation(CreateReservationRequest req, User guest) {

        ApartmentUnit unit = unitRepository.findById(req.getUnitId())
                .orElseThrow();

        // provjeri dostupnost
        availabilityService.checkAvailability(unit.getId(), req.getFromDate(), req.getToDate());

        // izračunaj cijenu
        BigDecimal totalPrice = unit.getPricePerNight()
                .multiply(BigDecimal.valueOf(ChronoUnit.DAYS.between(req.getFromDate(), req.getToDate())));

        // naplata
        paymentService.charge(guest, req.getCardToken(), totalPrice);

        // kreiraj rezervaciju
        Reservation res = new Reservation(
                UUID.randomUUID(),
                unit.getId(),
                guest,
                req.getFromDate(),
                req.getToDate(),
                totalPrice,
                ReservationStatus.PAID
        );
        reservationRepo.save(res);

        // blokiraj datume
        availabilityService.bookDates(unit.getId(), req.getFromDate(), req.getToDate());

        // update iCal feed (MVP – samo blokiranje)
        List<ChannelSync> syncs = syncRepo.findByUnitId(unit.getId());
        for(ChannelSync sync : syncs) {
            // MVP: samo blokiramo datume u AvailabilityDay
            // Booking/Airbnb ih vide kroz iCal EXPORT
            availabilityService.bookDates(unit.getId(), req.getFromDate(), req.getToDate());
            // kasnije: push događaja na Airbnb/Booking API
        }

        // provizija
        commissionService.createPayout(res);

        return ReservationResponse.from(res);
    }

    private BigDecimal calculatePrice(
            ApartmentUnit unit,
            LocalDate from,
            LocalDate to
    ) {
        long nights = ChronoUnit.DAYS.between(from, to);
        return unit.getPricePerNight()
                .multiply(BigDecimal.valueOf(nights));
    }


}

