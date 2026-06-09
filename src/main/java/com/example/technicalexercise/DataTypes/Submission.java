package com.example.technicalexercise.DataTypes;

public class Submission {

    private ApiBin[] bins;
    private int binCount;

    public Submission() {}

    public Submission(ApiBin[] bins, int binCount) {
        this.bins = bins;
        this.binCount = binCount;
    }

    public ApiBin[] getBins() {
        return bins;
    }

    public void setBins(ApiBin[] bins) {
        this.bins = bins;
    }

    public int getBinCount() {
        return binCount;
    }

    public void setBinCount(int binCount) {
        this.binCount = binCount;
    }
}


