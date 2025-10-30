package org.ivanov.eventproducer.scheduling;

import org.ivanov.avro.Event;
import org.ivanov.eventproducer.producer.EventProducer;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.UUID;

public class EventScheduler {
    private final EventProducer eventProducer;

    public EventScheduler(EventProducer eventProducer) {
        this.eventProducer = eventProducer;
    }

    @Scheduled(fixedRateString = "${event.generation.interval-ms}")
    public void sendEvent() {
        Event event = Event.newBuilder()
                .setUid(UUID.randomUUID().toString())
                .setSubject("subject")
                .setDescription("description")
                .build();

        eventProducer.send(event);
        System.out.println("Sent: " + event);
    }
}
