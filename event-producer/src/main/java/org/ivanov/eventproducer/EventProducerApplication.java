package org.ivanov.eventproducer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EventProducerApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(EventProducerApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("Avro Event producer started");
    }
}