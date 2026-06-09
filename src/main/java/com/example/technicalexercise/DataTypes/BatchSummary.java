package com.example.technicalexercise.DataTypes;

public class BatchSummary {
    private long totalValueOfAllTransactions;
    private int countOfTransactions;

    public BatchSummary(long total, int count) {
        this.totalValueOfAllTransactions = total;
        this.countOfTransactions = count;
    }

    public long getTotalValueOfAllTransactions() {
        return totalValueOfAllTransactions;
    }

    public int getCountOfTransactions() {
        return countOfTransactions;
    }
}
