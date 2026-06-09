package com.example.technicalexercise.Services;

import com.example.technicalexercise.DataTypes.Transaction;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.example.technicalexercise.Utils.BalanceTracker;
import com.lmax.disruptor.RingBuffer;
import org.springframework.stereotype.Service;

@Service
public class BankAccountServiceImpl implements BankAccountService {

    private final RingBuffer<TransactionEvent> ringBuffer;
    private final BalanceTracker balanceTracker;

    public BankAccountServiceImpl(RingBuffer<TransactionEvent> newRingBuffer, BalanceTracker balanceTracker) {
        this.ringBuffer = newRingBuffer;
        this.balanceTracker = balanceTracker;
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
        return (double) balanceTracker.getBalanceDouble();
    }

}