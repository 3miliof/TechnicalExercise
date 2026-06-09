package com.example.technicalexercise.DataTypes;

public class Submission {

    private final ApiBin[] bins;
    private final int binCount;

    public Submission(ApiBin[] bins, int binCount) {
        this.bins = bins;
        this.binCount = binCount;
    }

    public ApiBin[] getBins() {
        return bins;
    }

    public int getBinCount() {
        return binCount;
    }

}


