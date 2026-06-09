package com.example.technicalexercise.Configuration;

import com.example.technicalexercise.Utils.BalanceTracker;
import com.example.technicalexercise.Utils.TransactionEventFactory;
import com.example.technicalexercise.EventHandlers.BatchEventHandler;
import com.example.technicalexercise.Publisher.SubmissionPublisher;
import com.example.technicalexercise.DataTypes.TransactionEvent;
import com.lmax.disruptor.dsl.Disruptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Executors;

@Configuration
public class DisruptorConfiguration {

    @Bean
    public Disruptor<TransactionEvent> disruptor(SubmissionPublisher publisher, BalanceTracker balanceTracker) {

        int bufferSize = 1024;

        Disruptor<TransactionEvent> disruptor =
                new Disruptor<>(
                        new TransactionEventFactory(),
                        bufferSize,
                        Executors.defaultThreadFactory()
                );

        disruptor.handleEventsWith(new BatchEventHandler(publisher, balanceTracker));

        disruptor.start();

        return disruptor;
    }

    @Bean
    public com.lmax.disruptor.RingBuffer<TransactionEvent> ringBuffer(
            Disruptor<TransactionEvent> disruptor) {
        return disruptor.getRingBuffer();
    }
}
