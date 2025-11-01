package org.ivanov.eventconsumer.consumer;

import org.ivanov.avro.Event;
import org.ivanov.eventconsumer.model.EventEntity;
import org.ivanov.eventconsumer.repository.EventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {
    private static final Logger log = LoggerFactory.getLogger(EventConsumer.class);

    private final EventRepository repository;

    public EventConsumer(EventRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "events", groupId = "event-group")
    public void listen(Event event) {
        EventEntity entity = new EventEntity();
        entity.setUid(event.getUid());
        entity.setSubject(event.getSubject());
        entity.setDescription(event.getDescription());

        repository.save(entity);

        log.info("Saved: {}", entity);
    }
}
