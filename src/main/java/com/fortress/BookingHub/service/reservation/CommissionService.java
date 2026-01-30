package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.entity.Reservation;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CommissionService {

    private static final BigDecimal COMMISSION = new BigDecimal("0.10");

    public void createPayout(Reservation reservation) {

        BigDecimal platformFee =
                reservation.getTotalPrice()
                        .multiply(COMMISSION);

        BigDecimal hostAmount =
                reservation.getTotalPrice()
                        .subtract(platformFee);

        // 1️⃣ snimi platform fee
        // 2️⃣ kreiraj payout za hosta
    }
}
