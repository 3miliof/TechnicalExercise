package com.example.technicalexercise.Publisher;

import com.example.technicalexercise.DataTypes.Submission;
import org.springframework.web.reactive.function.client.WebClient;

public class SubmissionPublisher {

    private final WebClient client;

    public SubmissionPublisher(WebClient.Builder builder) {
        this.client = builder
                .baseUrl("http://localhost:8080")
                .build();
    }

    public void publish(Submission submission) {
        client.post()
                .uri("/audit/submit")
                .bodyValue(submission)
                .retrieve()
                .bodyToMono(Void.class)
                .onErrorResume(e -> {
                    System.out.println("Failed to send submission: " + e.getMessage());
                    return reactor.core.publisher.Mono.empty();
                })
                .subscribe();
    }
}

