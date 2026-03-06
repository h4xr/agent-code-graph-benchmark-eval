package com.benchmark.taint;

public class SqlExecutor {
    // Sink
    public void execute(String sql) {
        System.out.println("Executing SQL: " + sql);
        // This is where a CPG data-flow tracker should flag if `sql` is influenced by
        // user input.
    }
}
