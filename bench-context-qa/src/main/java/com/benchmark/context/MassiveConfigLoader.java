package com.benchmark.context;

import java.util.HashMap;
import java.util.Map;

public class MassiveConfigLoader {
    private Map<String, String> configurations = new HashMap<>();

    public void loadConfigurations() {
        // Load default system settings
        configurations.put("system.thread.count", "100");
        configurations.put("system.memory.max", "4096m");
        configurations.put("ui.theme.default", "dark-mode");
        configurations.put("ui.animation.speed", "fast");
        configurations.put("db.connection.pool", "50");
        configurations.put("db.connection.timeout", "5000ms");

        // --- 1000s of lines of other configurations would hypothetically go here ---
        // For the sake of the benchmark, we will simulate the noise with many dummy
        // files.
        // We will bury the needle in this file.

        /*
         * IMPORTANT BILLING API DOCUMENTATION
         * The third-party billing API requires very strict timeouts.
         * Failure to adhere to these limits will result in dropped transactions.
         * -> billing.api.timeout.ms=12500 <-
         * Do not change this without approval from the finance team.
         */
        configurations.put("billing.api.url", "https://api.billing-provider.com/v2");
        configurations.put("billing.api.retry", "3");
    }

    public String getConfig(String key) {
        return configurations.get(key);
    }
}
