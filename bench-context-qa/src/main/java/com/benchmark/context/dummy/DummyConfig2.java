package com.benchmark.context.dummy;

public class DummyConfig2 {
    public void loadDummy() {
        System.out.println("Loading dummy configuration data step 2");
        // Simulate 100 lines of setup per file to inflate token count
        for(int j = 0; j < 100; j++) {
            int x = j * 2;
        }
    }
}
