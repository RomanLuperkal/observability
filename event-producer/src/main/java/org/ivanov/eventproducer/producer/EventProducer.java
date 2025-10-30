package org.ivanov.eventproducer.producer;

import org.ivanov.avro.Event;

public interface EventProducer {
    void send(Event event);
}
