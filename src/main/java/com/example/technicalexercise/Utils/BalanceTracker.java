package com.example.technicalexercise.Utils;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class BalanceTracker {
    private final AtomicLong balance = new AtomicLong();

    public void addValue(int value) {
        balance.addAndGet(value);
    }

    public double getBalanceDouble() {
        return (double) balance.get() / 100;
    }

    public long getBalanceLong() { return balance.get(); }
}