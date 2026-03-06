package com.benchmark.deadcode;

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment: " + amount);
        authorizeCard();
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Refunding credit card: " + amount);
    }

    private void authorizeCard() {
        System.out.println("Authorizing card");
    }
    
    // Dead method - name is used elsewhere (in CryptoProcessor)
    // Pure text search for "validateWallet" will find this and CryptoProcessor's method,
    // failing to realize this specific one is dead.
    public void validateWallet() {
        System.out.println("Validating wallet but this is credit card (DEAD)");
    }
}
