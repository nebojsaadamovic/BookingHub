package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.entity.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

    public void charge(
            User user,
            String cardToken,
            BigDecimal amount
    ) {
        // ako cardToken postoji → koristi ga
        // ako ne → frontend šalje novi token
        // PayTen API call
        // ako fail → throw exception
    }
}
//Ti nikad ne vidiš broj kartice.