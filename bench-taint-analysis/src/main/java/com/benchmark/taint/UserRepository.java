package com.benchmark.taint;

public class UserRepository {
    private SqlExecutor executor = new SqlExecutor();

    public void findUser(String username) {
        String query = "SELECT * FROM users WHERE name = '" + username + "'"; // VULNERABILITY
        executor.execute(query);
    }
}
