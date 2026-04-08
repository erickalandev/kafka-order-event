package com.erickalandev.kafka_order_event.adapters.outbound.persistence.service;

import com.erickalandev.kafka_order_event.adapters.outbound.persistence.entity.OutboxEventEntity;
import com.erickalandev.kafka_order_event.adapters.outbound.persistence.repository.OutboxEventRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OutboxPublisher {

    private final OutboxEventRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OutboxPublisher(OutboxEventRepository repository, KafkaTemplate<String, String> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    public void publishEvents() {

        List<OutboxEventEntity> events = repository.findByProcessedFalse();

        for (OutboxEventEntity event : events) {

            kafkaTemplate.send("order-topic", event.getPayload());

            event.setProcessed(true);

            repository.save(event);
        }
    }
}
