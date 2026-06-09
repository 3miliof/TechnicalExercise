package com.example.technicalexercise.Services;

import com.example.technicalexercise.DataTypes.Transaction;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.lmax.disruptor.RingBuffer;
import org.springframework.stereotype.Service;

@Service
public class BankAccountServiceImpl implements BankAccountService {

    private final RingBuffer<TransactionEvent> ringBuffer;

    public BankAccountServiceImpl(RingBuffer<TransactionEvent> newRingBuffer) {
        this.ringBuffer = newRingBuffer;
    }

    @Override
    public void processTransaction(Transaction transaction) {

        long seq = ringBuffer.next();

        try {
            TransactionEvent event = ringBuffer.get(seq);

            event.setID(transaction.getTransactionID());
            event.setValue(transaction.getTransactionValue()
                    .movePointRight(2)
                    .intValueExact());
        } finally {
            ringBuffer.publish(seq);
        }
    }

    @Override
    public double retrieveBalance() {
        return 0; // optional extension later
    }
}