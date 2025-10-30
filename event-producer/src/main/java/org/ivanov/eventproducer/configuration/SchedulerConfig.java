package org.ivanov.eventproducer.configuration;

import org.ivanov.eventproducer.producer.EventProducer;
import org.ivanov.eventproducer.scheduling.EventScheduler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SchedulerConfig {

    @Bean
    public EventScheduler eventScheduler(EventProducer eventProducer) {
        return new EventScheduler(eventProducer);
    }
}
