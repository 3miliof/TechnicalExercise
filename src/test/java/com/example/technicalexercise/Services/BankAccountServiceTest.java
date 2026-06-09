package com.example.technicalexercise.Services;

import com.example.technicalexercise.DataTypes.Transaction;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.example.technicalexercise.EventHandlers.BatchEventHandler;
import com.example.technicalexercise.Utils.BalanceTracker;
import com.lmax.disruptor.RingBuffer;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class BankAccountServiceImplTest {

    @Test
    void sends1000EventsToRingBuffer() {
        RingBuffer<TransactionEvent> ringBuffer = mock(RingBuffer.class);
        BalanceTracker balanceTracker = mock(BalanceTracker.class);

        TransactionEvent event = new TransactionEvent();
        when(ringBuffer.next()).thenReturn(0L);
        when(ringBuffer.get(0L)).thenReturn(event);

        BankAccountServiceImpl service = new BankAccountServiceImpl(ringBuffer, balanceTracker);

        Transaction tx = new Transaction();
        tx.setTransactionID(1);
        tx.setTransactionValue(10.0);

        for (int i = 0; i < 1000; i++) {
            service.processTransaction(tx);
        }

        verify(ringBuffer, times(1000)).next();
        verify(ringBuffer, times(1000)).publish(0L);
    }
}

