package com.benchmark.deadcode;

public class CryptoProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing crypto payment: " + amount);
        validateWallet();
    }

    // Dead method - never called for CryptoProcessor, but refundPayment is called on CreditCardProcessor
    // Pure text agent might see "refundPayment" called elsewhere and think this is alive.
    @Override
    public void refundPayment(double amount) {
        System.out.println("Refunding crypto: " + amount);
    }

    public void validateWallet() {
        System.out.println("Validating crypto wallet");
    }
}
