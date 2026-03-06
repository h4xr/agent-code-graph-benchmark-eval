package com.benchmark.localrefactor;

import java.util.ArrayList;
import java.util.List;

public class LegacyDataProcessor {

    public static class User {
        private String name;
        private Integer age;
        private String status;

        public User(String name, Integer age, String status) {
            this.name = name;
            this.age = age;
            this.status = status;
        }

        public String getName() {
            return name;
        }

        public Integer getAge() {
            return age;
        }

        public String getStatus() {
            return status;
        }
    }

    // Agent task: Refactor this to use Stream API
    public List<String> getActiveAdultUserNames(List<User> users) {
        if (users == null) {
            return new ArrayList<>();
        }

        List<String> activeAdultNames = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user != null) {
                if ("ACTIVE".equals(user.getStatus())) {
                    if (user.getAge() != null && user.getAge() >= 18) {
                        if (user.getName() != null && !user.getName().isEmpty()) {
                            activeAdultNames.add(user.getName().toUpperCase());
                        }
                    }
                }
            }
        }
        return activeAdultNames;
    }

    // Agent task: Refactor this to use Optional and concise if statement
    public String findUserStatusOrDefault(List<User> users, String targetName) {
        if (users != null && targetName != null) {
            for (User user : users) {
                if (user != null && targetName.equals(user.getName())) {
                    if (user.getStatus() != null) {
                        return user.getStatus();
                    }
                }
            }
        }
        return "UNKNOWN";
    }
}
