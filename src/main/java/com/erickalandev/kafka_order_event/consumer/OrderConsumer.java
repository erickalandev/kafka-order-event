package com.erickalandev.kafka_order_event.consumer;

import com.erickalandev.kafka_order_event.config.KafkaTopics;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.idempotency.IdempotencyService;
import com.erickalandev.kafka_order_event.patterns.factory.OrderProcessorFactory;
import com.erickalandev.kafka_order_event.patterns.template.AbstractOrderProcessor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final IdempotencyService idempotencyService;

    private final OrderProcessorFactory orderProcessorFactory;

    public OrderConsumer(IdempotencyService idempotencyService, OrderProcessorFactory orderProcessorFactory) {
        this.idempotencyService = idempotencyService;
        this.orderProcessorFactory = orderProcessorFactory;
    }

    /*
     * O KafkaListener faz o metodo "escutar" um topico kafka.
     * Sempre que uma mensagem chegar no topico,
     * esse metodo sera executado automaticamente.
     */
    @KafkaListener(topics = KafkaTopics.ORDER_TOPIC, groupId = "order-group")
    public void consume(OrderEvent event) {
//        Regra foi migrada para AbstractOrderProcessor a utilização dele é atraves da herança
//        e quem herdou foram as estrategias DigitalProductProcessor e PhysicalProductProcessor
//        para entender melhor so entrar nelas.

        System.out.println("Evento recebido do Kafka!");
        System.out.println("OrderId: " + event.getOrderId());
//        System.out.println("Produto: " + event.getProduct());
//        System.out.println("Preço: " + event.getPrice());
//
//        String eventId = event.getOrderId();
//
//        if (idempotencyService.isAlreadyProcessed(eventId)) {
//            System.out.println("Evento duplicado ignorado");
//            return;
//        }
//
//        System.out.println("Processando Pedido");
//
//        idempotencyService.markAsProcessed(eventId);
//        orderProcessorFactory.getProcessor(event.getType()).process(event);
        AbstractOrderProcessor processor =
                orderProcessorFactory.getProcessor(event.getType());

        processor.processEvent(event);

    }
}
