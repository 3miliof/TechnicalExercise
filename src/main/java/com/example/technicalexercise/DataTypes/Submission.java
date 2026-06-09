package com.example.technicalexercise.DataTypes;

public class Submission {

    private ApiBin[] bins;
    private int binCount;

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


