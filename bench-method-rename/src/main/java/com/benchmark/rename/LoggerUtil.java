package com.benchmark.rename;

public class LoggerUtil {

    // Agent task: Rename this deeply utilized method to 'logEvent'
    // A CPG tool can query callers accurately. A text tool has to scan everything.
    public static void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}
