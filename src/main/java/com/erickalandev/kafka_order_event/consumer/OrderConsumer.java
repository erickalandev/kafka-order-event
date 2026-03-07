package com.erickalandev.kafka_order_event.consumer;

import com.erickalandev.kafka_order_event.config.KafkaTopics;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.idempotency.IdempotencyService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final IdempotencyService idempotencyService;

    public OrderConsumer(IdempotencyService idempotencyService) {
        this.idempotencyService = idempotencyService;
    }

    /*
     * O KafkaListener faz o metodo "escutar" um topico kafka.
     * Sempre que uma mensagem chegar no topico,
     * esse metodo sera executado automaticamente.
     */
    @KafkaListener(topics = KafkaTopics.ORDER_TOPIC, groupId = "order-group")
    public void consume(OrderEvent event) {
        System.out.println("Evento recebido do Kafka!");
        System.out.println("OrderId: " + event.getOrderId());
        System.out.println("Produto: " + event.getProduct());
        System.out.println("Preço: " + event.getPrice());

        String eventId = event.getOrderId();

        if (idempotencyService.isAlreadyProcessed(eventId)) {
            System.out.println("Evento duplicado ignorado");
            return;
        }

        System.out.println("Processando Pedido");

        idempotencyService.markAsProcessed(eventId);
        System.out.println("Pedido processado com sucesso");
    }
}
