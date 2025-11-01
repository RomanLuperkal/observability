package org.ivanov.eventproducer.producer;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.ivanov.avro.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventProducerImpl implements EventProducer {

    private static final Logger log = LoggerFactory.getLogger(EventProducerImpl.class);

    private final KafkaTemplate<String, Event> kafkaTemplate;

    @Value("${event.topic}")
    private String topic;

    public EventProducerImpl(KafkaTemplate<String, Event> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void send(Event event) {
        kafkaTemplate.send(new ProducerRecord<>(topic, event.getUid(), event));

        log.info("Sent: {}", event);
    }
}
