package com.example.technicalexercise.TransactionProducerScheduler;

import com.example.technicalexercise.Services.TransactionPublisherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TransactionProducerScheduler {

    private final TransactionPublisherService service;

    public TransactionProducerScheduler(TransactionPublisherService service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 40)
    public void creditTask() {
        service.sendTransaction(true).subscribe();
    }

    @Scheduled(fixedRate = 40)
    public void debitTask() {
        service.sendTransaction(false).subscribe();
    }
}