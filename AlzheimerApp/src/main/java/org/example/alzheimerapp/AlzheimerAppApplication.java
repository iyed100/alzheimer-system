package org.example.alzheimerapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AlzheimerAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlzheimerAppApplication.class, args);
    }

}
