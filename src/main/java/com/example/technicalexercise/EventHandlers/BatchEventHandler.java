package com.example.technicalexercise.EventHandlers;

import com.example.technicalexercise.DataTypes.Bin;
import com.example.technicalexercise.Publisher.SubmissionPublisher;
import com.example.technicalexercise.Utils.BalanceTracker;
import com.example.technicalexercise.Utils.SubmissionMapper;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.lmax.disruptor.EventHandler;


public class BatchEventHandler implements EventHandler<TransactionEvent> {

    private static final int WINDOW_SIZE = 1000;

    private final int[] ids = new int[WINDOW_SIZE];
    private final int[] values = new int[WINDOW_SIZE];
    private final int[] order = new int[WINDOW_SIZE];

    private final Bin[] bins = new Bin[WINDOW_SIZE];
    private final SubmissionPublisher publisher;

    private final SubmissionMapper mapper = new SubmissionMapper();

    private int index = 0;

    private final BalanceTracker balanceTracker;

    public BatchEventHandler(SubmissionPublisher publisher, BalanceTracker balanceTracker) {
        this.publisher = publisher;
        this.balanceTracker = balanceTracker;

        for (int i = 0; i < WINDOW_SIZE; i++) {
            bins[i] = new Bin(WINDOW_SIZE);
        }
    }

    @Override
    public void onEvent(TransactionEvent event, long sequence, boolean endOfBatch) {

        ids[index] = event.getID();
        values[index] = event.getValue();
        index++;

        balanceTracker.addValue(event.getValue());

        if (index == WINDOW_SIZE) {
            submit(index);
            index = 0;
        }
    }

    private void submit(int size) {

        for (int i = 0; i < size; i++) {
            order[i] = i;
        }

        quickSort(order, 0, size - 1, values);

        for (int i = 0; i < size; i++) {
            bins[i].reset();
        }

        int binCount = 0;

        for (int k = 0; k < size; k++) {
            int idx = order[k];
            int id = ids[idx];
            int value = values[idx];
            int cost = Math.abs(value);

            boolean placed = false;

            for (int b = 0; b < binCount; b++) {
                if (bins[b].canFit(cost)) {
                    bins[b].add(id, value, cost);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                Bin bin = bins[binCount++];
                bin.add(id, value, cost);
            }
        }

        publisher.publish(mapper.toSubmission(bins, binCount));
    }

    private void quickSort(int[] order, int left, int right, int[] values) {
        int i = left;
        int j = right;

        int pivot = Math.abs(values[order[(left + right) >>> 1]]);

        while (i <= j) {

            while (Math.abs(values[order[i]]) > pivot) {
                i++;
            }

            while (Math.abs(values[order[j]]) < pivot) {
                j--;
            }

            if (i <= j) {
                int tmp = order[i];
                order[i] = order[j];
                order[j] = tmp;
                i++;
                j--;
            }
        }

        if (left < j) quickSort(order, left, j, values);
        if (i < right) quickSort(order, i, right, values);
    }
}
