package com.fortress.BookingHub.commons;


public class CustomExceptions {

    // Za zauzete datume
    public static class AvailabilityException extends RuntimeException {
        public AvailabilityException(String message) {
            super(message);
        }
    }

    // Za neuspešnu naplatu
    public static class PaymentException extends RuntimeException {
        public PaymentException(String message) {
            super(message);
        }
    }
}