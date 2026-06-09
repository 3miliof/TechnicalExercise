package com.example.technicalexercise.EventHandlers;

import com.example.technicalexercise.DataTypes.Bin;
import com.example.technicalexercise.Publisher.SubmissionPublisher;
import com.example.technicalexercise.DataTypes.Submission;
import com.example.technicalexercise.Utils.SubmissionMapper;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.lmax.disruptor.EventHandler;

public class BatchEventHandler implements EventHandler<TransactionEvent> {

    private static final int WINDOW_SIZE = 1000;
    private static final int LIMIT = 100_000_000;

    private final int[] ids = new int[WINDOW_SIZE];
    private final int[] values = new int[WINDOW_SIZE];
    private final int[] order = new int[WINDOW_SIZE];

    private final Bin[] bins = new Bin[WINDOW_SIZE];
    private final SubmissionPublisher publisher;

    private final SubmissionMapper mapper = new SubmissionMapper();

    private int index = 0;

    public BatchEventHandler(SubmissionPublisher publisher) {
        this.publisher = publisher;

        for (int i = 0; i < WINDOW_SIZE; i++) {
            bins[i] = new Bin(WINDOW_SIZE);
        }
    }

    @Override
    public void onEvent(TransactionEvent event, long sequence, boolean endOfBatch) {

        ids[index] = event.getID();
        values[index] = event.getValue();
        index++;

        if (index == WINDOW_SIZE) {
            submit(index);
            index = 0;
        }
    }

    private void submit(int size) {

        for (int i = 0; i < size; i++) {
            order[i] = i;
        }

        for (int i = 0; i < size - 1; i++) {
            int maxIdx = i;
            int maxAbs = Math.abs(values[order[i]]);

            for (int j = i + 1; j < size; j++) {
                int absVal = Math.abs(values[order[j]]);
                if (absVal > maxAbs) {
                    maxAbs = absVal;
                    maxIdx = j;
                }
            }

            int tmp = order[i];
            order[i] = order[maxIdx];
            order[maxIdx] = tmp;
        }

        int binCount = 0;
        for (int i = 0; i < WINDOW_SIZE; i++) {
            bins[i].reset();
        }

        // First-Fit Decreasing
        for (int k = 0; k < size; k++) {
            int id = ids[order[k]];
            int cost = Math.abs( values[order[k]]);

            boolean placed = false;

            for (int b = 0; b < binCount; b++) {
                if (bins[b].canFit(cost)) {
                    bins[b].add(ids[order[k]],  values[order[k]], cost);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                Bin bin = bins[binCount++];
                bin.add(id,  values[order[k]], cost);
            }
        }

        Submission submission = mapper.toSubmission(bins, binCount);

        publisher.publish(submission);
    }
}
