package com.benchmark.deadcode;

public interface PaymentProcessor {
    void processPayment(double amount);
    void refundPayment(double amount); // Might be dead in some implementations
}
