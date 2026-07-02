package com.testing.friend.model;

public class DelaySimulator {
    public void executeDelay(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
