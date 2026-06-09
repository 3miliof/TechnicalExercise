package com.example.technicalexercise.DataTypes;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Transaction
{
    private int transactionID;
    private BigDecimal transactionValue;

    public int getTransactionID()
    {
        return this.transactionID;
    }

    public BigDecimal getTransactionValue()
    {
        return this.transactionValue;
    }

    public void setTransactionID(int id) { this.transactionID = id; }

    public void setTransactionValue(double value) {
        this.transactionValue = BigDecimal.valueOf(BigDecimal
                .valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue());
    }
}
