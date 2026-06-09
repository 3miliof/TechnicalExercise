package com.example.technicalexercise.DataTypes;

public final class Bin {
    public final int[] ids;
    public final int[] values;
    public int count;
    public long total;

    private static final int LIMIT = 100_000_000;

    public Bin(int capacity) {
        this.ids = new int[capacity];
        this.values = new int[capacity];
    }

    public void reset() {
        count = 0;
        total = 0;
    }

    public boolean canFit(int cost) {
        return total + cost <= LIMIT;
    }

    public void add(int id, int value, int cost) {
        ids[count] = id;
        values[count] = value;
        total += cost;
        count++;
    }
}

