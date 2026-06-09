package com.example.technicalexercise.Services;

import com.example.technicalexercise.DataTypes.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.security.SecureRandom;

@Service
public class TransactionPublisherService {

    private final WebClient client;
    private final SecureRandom random = new SecureRandom();
    private final String url = "/transactions";

    public TransactionPublisherService(WebClient.Builder builder) {
        this.client = builder
                .baseUrl("http://localhost:8080")
                .build();
    }

    private int generateRandomId() {
        return random.nextInt(Integer.MAX_VALUE);
    }

    public Transaction produceTransaction(boolean credit) {

        double randomValue = random.nextDouble(200, 500000);

        if (!credit) {
            randomValue = -randomValue;
        }

        Transaction tx = new Transaction();
        tx.setTransactionID(generateRandomId());
        tx.setTransactionValue(randomValue);

        return tx;
    }

    public Mono<Void> sendTransaction(boolean credit) {
        Transaction tx = produceTransaction(credit);

        return client.post()
                .uri(url)
                .bodyValue(tx)
                .retrieve()
                .bodyToMono(Void.class)
                .onErrorResume(e -> {
                    System.out.println("Failed to send transaction: " + e.getMessage());
                    return reactor.core.publisher.Mono.empty();
                });
    }
}
