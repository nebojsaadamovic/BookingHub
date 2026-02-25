package com.fortress.BookingHub.service.reservation;

import com.fortress.BookingHub.entity.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PaymentService {

    public void charge(
            User user,
            Optional<String> cardToken,
            BigDecimal amount
    ) {
        // ako cardToken postoji → koristi ga
        // ako ne → frontend šalje novi token
        // PayTen API call
        // ako fail → throw exception
    }
}
//Ti nikad ne vidiš broj kartice.