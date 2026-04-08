package com.erickalandev.kafka_order_event.adapters.inbound.consumer;

import com.erickalandev.kafka_order_event.config.KafkaTopics;
import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.domain.ports.inbound.ProcessOrderPort;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final ProcessOrderPort processOrderPort;
    private final OrderMapperEvent orderMapperEvent;

    public OrderConsumer(ProcessOrderPort processOrderPort, OrderMapperEvent orderMapperEvent) {
        this.processOrderPort = processOrderPort;
        this.orderMapperEvent = orderMapperEvent;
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
        Order order = orderMapperEvent.toDomain(event);
        processOrderPort.process(order);

    }
}
