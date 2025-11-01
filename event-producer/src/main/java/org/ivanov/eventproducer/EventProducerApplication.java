package org.ivanov.eventproducer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EventProducerApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(EventProducerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(EventProducerApplication.class, args);
    }

    @Override
    public void run(String... args) {
        log.info("Avro Event producer started");
    }
}