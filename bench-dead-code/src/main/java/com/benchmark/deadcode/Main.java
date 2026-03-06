package com.benchmark.deadcode;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor cc = new CreditCardProcessor();
        PaymentProcessor crypto = new CryptoProcessor();

        executePayment(cc, 100.0);
        executePayment(crypto, 50.0);

        cc.refundPayment(25.0);
        // crypto.refundPayment is never called, making it dead code,
        // but refundPayment is called on 'cc', testing polymorphic dead code detection.
    }

    private static void executePayment(PaymentProcessor processor, double amount) {
        processor.processPayment(amount);
    }
}
