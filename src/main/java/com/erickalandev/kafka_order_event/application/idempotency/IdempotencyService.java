package com.erickalandev.kafka_order_event.application.idempotency;

import org.springframework.stereotype.Service;

@Service
public class IdempotencyService {

    private final ProcessedEventRepository processedEventRepository;

    public IdempotencyService(ProcessedEventRepository processedEventRepository) {
        this.processedEventRepository = processedEventRepository;
    }

    public boolean isAlreadyProcessed(String eventId) {
        return processedEventRepository.existsByEventId(eventId);
    }

    public void markAsProcessed(String eventId) {
        processedEventRepository.save(new ProcessedEvent(eventId));
    }
}
