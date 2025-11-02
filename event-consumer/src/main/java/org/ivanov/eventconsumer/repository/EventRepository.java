package org.ivanov.eventconsumer.repository;

import org.ivanov.eventconsumer.model.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntity, String> {
}