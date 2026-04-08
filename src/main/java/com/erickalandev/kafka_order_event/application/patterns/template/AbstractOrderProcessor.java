package com.erickalandev.kafka_order_event.application.patterns.template;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.domain.model.valueobject.OrderId;
import com.erickalandev.kafka_order_event.application.idempotency.IdempotencyService;

public abstract class AbstractOrderProcessor {

    private final IdempotencyService idempotencyService;

    protected AbstractOrderProcessor(IdempotencyService idempotencyService) {
        this.idempotencyService = idempotencyService;
    }

    public final void processEvent(Order order) {
        OrderId orderId = order.getOrderId();
        if (idempotencyService.isAlreadyProcessed(orderId.getValue())) {
            System.out.println("Evento duplicado ignorado");
        }
        validate(orderId.getValue());
        process(order);
        idempotencyService.markAsProcessed(orderId.getValue());
        System.out.println("Evento processado com sucesso");
    }

    protected void validate(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new RuntimeException("orderId não pode ser nulo");
        }
    }

    protected abstract void process(Order order);
}
