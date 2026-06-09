package com.example.technicalexercise.Utils;

import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.lmax.disruptor.EventFactory;

public class TransactionEventFactory implements EventFactory<TransactionEvent> {
    @Override
    public TransactionEvent newInstance() {
        return new TransactionEvent();
    }
}