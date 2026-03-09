package com.erickalandev.kafka_order_event.patterns.template;

import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.idempotency.IdempotencyService;

public abstract class AbstractOrderProcessor {

    private final IdempotencyService idempotencyService;

    protected AbstractOrderProcessor(IdempotencyService idempotencyService) {
        this.idempotencyService = idempotencyService;
    }

    public final void processEvent(OrderEvent event) {
        String eventId = event.getOrderId();
        if (idempotencyService.isAlreadyProcessed(eventId)) {
            System.out.println("Evento duplicado ignorado");
        }
        validate(eventId);
        process(event);
        idempotencyService.markAsProcessed(eventId);
        System.out.println("Evento processado com sucesso");
    }

    protected void validate(String eventId) {
        if (eventId == null || eventId.isBlank()) {
            throw new RuntimeException("orderId não pode ser nulo");
        }
    }

    protected abstract void process(OrderEvent event);
}
