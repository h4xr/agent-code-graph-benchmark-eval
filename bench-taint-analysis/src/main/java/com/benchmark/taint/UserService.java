package com.benchmark.taint;

public class UserService {
    private UserValidator validator = new UserValidator();
    private UserRepository repository = new UserRepository();

    public void processUserString(String data) {
        // Taint flows into 'data'
        boolean isValid = validator.validate(data);

        if (isValid) {
            String dbQueryPart = data; // Re-assigned
            repository.findUser(dbQueryPart);
        }
    }
}
