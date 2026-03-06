package com.benchmark.godclass;

import java.util.HashMap;
import java.util.Map;

public class ECommerceEngine {
    // Payment specific
    private String gatewayUrl;
    private String merchantId;

    // Inventory specific
    private Map<String, Integer> stockLevels = new HashMap<>();

    // User specific
    private Map<String, String> userSessions = new HashMap<>();

    public void init() {
        this.gatewayUrl = "https://api.gateway.com";
        this.merchantId = "MERCHANT-123";
    }

    // High cohesion block 1: Payment processing
    public boolean processPayment(String method, double amount) {
        System.out.println("Processing " + amount + " via " + gatewayUrl + " for " + merchantId);
        return amount > 0;
    }

    public void refund(double amount) {
        System.out.println("Refunding " + amount + " via " + gatewayUrl);
    }

    // High cohesion block 2: Inventory
    public void addStock(String item, int quantity) {
        stockLevels.put(item, stockLevels.getOrDefault(item, 0) + quantity);
    }

    public boolean checkStock(String item, int required) {
        return stockLevels.getOrDefault(item, 0) >= required;
    }

    // High cohesion block 3: User sessions
    public void login(String userId) {
        userSessions.put(userId, "SESSION-" + System.currentTimeMillis());
    }

    public boolean isLoggedIn(String userId) {
        return userSessions.containsKey(userId);
    }

    // Entangled method
    // A CPG tool could easily identify the cohesive clusters and the entangled
    // methods
    // while a pure text tool would struggle to refactor this intelligently.
    public boolean checkout(String userId, String item, double amount) {
        if (!isLoggedIn(userId))
            return false;
        if (!checkStock(item, 1))
            return false;
        if (processPayment("credit", amount)) {
            stockLevels.put(item, stockLevels.get(item) - 1);
            return true;
        }
        return false;
    }
}
