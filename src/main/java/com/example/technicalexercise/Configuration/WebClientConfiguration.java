package com.example.technicalexercise.Configuration;

import com.example.technicalexercise.Publisher.SubmissionPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfiguration {

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public SubmissionPublisher submissionPublisher(WebClient.Builder builder) {
        return new SubmissionPublisher(builder);
    }

}
