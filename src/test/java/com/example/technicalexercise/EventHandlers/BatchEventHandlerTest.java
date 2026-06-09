package com.example.technicalexercise.EventHandlers;

import com.example.technicalexercise.DataTypes.Submission;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.example.technicalexercise.Publisher.SubmissionPublisher;
import com.example.technicalexercise.Utils.BalanceTracker;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class BatchEventHandlerTest {

    @Test
    void producesSubmissionAfter1000Events()  {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);
        BalanceTracker balanceTracker = mock(BalanceTracker.class);

        BatchEventHandler handler = new BatchEventHandler(publisher, balanceTracker);

        // Build 1000 events
        for (int i = 0; i < 1000; i++) {
            TransactionEvent event = new TransactionEvent();
            event.setID(i + 1);
            event.setValue(100000000); // any value

            handler.onEvent(event, i, false);
        }

        ArgumentCaptor<Submission> captor = ArgumentCaptor.forClass(Submission.class);
        verify(publisher).publish(captor.capture());

        Submission submission = captor.getValue();

        //Check max bin limit - 1000 bins with 1 transaction each
        assertEquals(1000, submission.binCount());
        for (int i = 0; i < submission.binCount(); i++) {
            assertEquals(1, submission.bins()[i].getCount());
        }
    }

    @Test
    void splitAcrossMultipleBins() {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);
        BalanceTracker balanceTracker = mock(BalanceTracker.class);

        BatchEventHandler handler = new BatchEventHandler(publisher, balanceTracker);

        // Build 1000 events
        for (int i = 0; i < 1000; i++) {
            TransactionEvent event = new TransactionEvent();
            event.setID(i + 1);
            event.setValue(50000000); // any value

            handler.onEvent(event, i, false);
        }

        ArgumentCaptor<Submission> captor = ArgumentCaptor.forClass(Submission.class);
        verify(publisher).publish(captor.capture());

        Submission submission = captor.getValue();

        //Check bin filled as expected - 500 bins with 2 transactions each
        assertEquals(500, submission.binCount());
        for (int i = 0; i < submission.binCount(); i++) {
            assertEquals(2, submission.bins()[i].getCount());
        }
    }

    @Test
    void splitAcrossMultipleBinsUneven() {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);
        BalanceTracker balanceTracker = mock(BalanceTracker.class);

        BatchEventHandler handler = new BatchEventHandler(publisher, balanceTracker);

        // Build 1000 events
        for (int i = 0; i < 1000; i++) {
            TransactionEvent event = new TransactionEvent();
            event.setID(i + 1);
            event.setValue(30000000); // any value

            handler.onEvent(event, i, false);
        }

        ArgumentCaptor<Submission> captor = ArgumentCaptor.forClass(Submission.class);
        verify(publisher).publish(captor.capture());

        Submission submission = captor.getValue();

        //Check bin filled as expected - 500 bins with 2 transactions each
        assertEquals(334, submission.binCount());
        for (int i = 0; i < submission.binCount()-1; i++) {
            assertEquals(3, submission.bins()[i].getCount());
        }
        assertEquals(1, submission.bins()[333].getCount());
    }

    @Test
    void testBalance() {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);
        BalanceTracker balanceTracker = new BalanceTracker();

        BatchEventHandler handler = new BatchEventHandler(publisher, balanceTracker);

        for (int i = 0; i < 5; i++) {
            TransactionEvent event = new TransactionEvent();
            event.setID(i + 1);
            event.setValue(20000);
            handler.onEvent(event, i, false);
        }

        assertEquals(1000.00, balanceTracker.getBalanceDouble(), 0.001);
        assertEquals(100000.0, balanceTracker.getBalanceLong());
    }
}

