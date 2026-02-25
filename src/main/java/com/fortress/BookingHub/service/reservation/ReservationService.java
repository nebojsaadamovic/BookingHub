package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.commons.CustomExceptions;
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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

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

    public ReservationResponse createReservation(CreateReservationRequest req, User user) {

        ApartmentUnit apartmentUnit = unitRepository.findById(req.getUnitId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Apartment unit not found"));
        // provjeri dostupnost
        try {
            availabilityService.checkAvailability(apartmentUnit.getId(), req.getFromDate(), req.getToDate());
        } catch (RuntimeException e) {
            throw new CustomExceptions.AvailabilityException(e.getMessage());
        }

        // izračunaj cijenu
        BigDecimal totalPrice = apartmentUnit.getPricePerNight()
                .multiply(BigDecimal.valueOf(ChronoUnit.DAYS.between(req.getFromDate(), req.getToDate())));

        // naplata (samo ako postoji cardToken)
        if (req.getCardToken() != null && !req.getCardToken().isEmpty()) {
            try {
                paymentService.charge(user, req.getCardToken(), totalPrice);
            } catch (RuntimeException e) { // ili specifična payment exception
                throw new CustomExceptions.PaymentException("Naplata nije uspela: " + e.getMessage());
            }
        } else {
            // nema tokena, preskačemo naplatu ili se može logovati info
            System.out.println("Korisnik nema card token, naplata preskočena.");
        }

        // kreiraj rezervaciju
        Reservation res = new Reservation(
                UUID.randomUUID(),
                user,
                req.getFromDate(),
                req.getToDate(),
                totalPrice,
                ReservationStatus.UNPAID,
                apartmentUnit
        );
        reservationRepo.save(res);

        // blokiraj datume
        availabilityService.bookDates(apartmentUnit.getId(), req.getFromDate(), req.getToDate());

        // update iCal feed (MVP – samo blokiranje)
        List<ChannelSync> syncs = syncRepo.findByUnitId(apartmentUnit.getId());
        for(ChannelSync sync : syncs) {
            // MVP: samo blokiramo datume u AvailabilityDay
            // Booking/Airbnb ih vide kroz iCal EXPORT
            availabilityService.bookDates(apartmentUnit.getId(), req.getFromDate(), req.getToDate());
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

