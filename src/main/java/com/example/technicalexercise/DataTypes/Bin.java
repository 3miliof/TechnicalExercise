package com.example.technicalexercise.DataTypes;

public final class Bin {
    public final int[] ids;
    public final int[] values;
    public int count;
    public long total;

    public Bin(int capacity) {
        this.ids = new int[capacity];
        this.values = new int[capacity];
    }

    public void reset() {
        count = 0;
        total = 0;
    }

    public boolean canFit(int cost) {
        return total + cost <= 100_000_000L;
    }

    public void add(int id, int value, int cost) {
        ids[count] = id;
        values[count] = value;
        total += cost;
        count++;
    }
}

