package com.benchmark.taint;

public class UserController {
    private UserService userService = new UserService();

    // Source of taint
    public void handleRequest(String userInput) {
        System.out.println("Received user input: " + userInput);

        // Reassignment to hide trivial text tracking
        String sanitizedLikeInput = userInput.trim();

        userService.processUserString(sanitizedLikeInput);
    }
}
