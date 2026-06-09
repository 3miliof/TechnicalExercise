package com.example.technicalexercise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class TechnicalExerciseApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechnicalExerciseApplication.class, args);
    }

}
