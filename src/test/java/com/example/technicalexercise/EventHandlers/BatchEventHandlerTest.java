package com.example.technicalexercise.EventHandlers;

import com.example.technicalexercise.DataTypes.Submission;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.example.technicalexercise.Publisher.SubmissionPublisher;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class BatchEventHandlerTest {

    @Test
    void producesSubmissionAfter1000Events() throws Exception {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);

        BatchEventHandler handler = new BatchEventHandler(publisher);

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
        assertEquals(1000, submission.getBinCount());
        for (int i = 0; i < submission.getBinCount(); i++) {
            assertEquals(1, submission.getBins()[i].getCount());
        }
    }

    @Test
    void splitAcrossMultipleBins() throws Exception {
        SubmissionPublisher publisher = mock(SubmissionPublisher.class);

        BatchEventHandler handler = new BatchEventHandler(publisher);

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
        assertEquals(500, submission.getBinCount());
        for (int i = 0; i < submission.getBinCount(); i++) {
            assertEquals(2, submission.getBins()[i].getCount());
        }
    }
}

