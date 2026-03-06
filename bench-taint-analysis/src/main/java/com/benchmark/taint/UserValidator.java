package com.benchmark.taint;

public class UserValidator {
    public boolean validate(String input) {
        // Dummy validation that doesn't actually remove SQL injection vectors
        return input != null && !input.isEmpty();
    }
}
