package com.example.technicalexercise.DataTypes;

public class ApiBin {

    private int[] ids;
    private int[] values;
    private int count;
    private long total;

    public ApiBin() {}

    public ApiBin(int[] ids, int[] values, int count, long total) {
        this.ids = ids;
        this.values = values;
        this.count = count;
        this.total = total;
    }

    public int[] getIds() {
        return ids;
    }

    public void setIds(int[] ids) {
        this.ids = ids;
    }

    public int[] getValues() {
        return values;
    }

    public void setValues(int[] values) {
        this.values = values;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }
}
