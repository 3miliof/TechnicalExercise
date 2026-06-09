package com.example.technicalexercise.DataTypes;

public class TransactionEvent {

    private int id;
    private int value;

    public int getID()
    {
        return this.id;
    }

    public int getValue()
    {
        return this.value;
    }

    public void setID(int id) { this.id = id; }

    public void setValue(int value) {
        this.value = value;
    }
}