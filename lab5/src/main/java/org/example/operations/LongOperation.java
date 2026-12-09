package org.example.operations;

public class LongOperation {
    public int executeSlowly() throws InterruptedException {
        Thread.sleep(5000);
        return 200;
    }
}