package com.erickalandev.kafka_order_event.adapters.outbound.processor;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.domain.ports.outbound.OrderProcessorPort;
import com.erickalandev.kafka_order_event.application.patterns.factory.OrderProcessorFactory;
import org.springframework.stereotype.Component;

@Component
public class OrderProcessorAdapter implements OrderProcessorPort {

    private final OrderProcessorFactory orderProcessorFactory;

    public OrderProcessorAdapter(OrderProcessorFactory orderProcessorFactory) {
        this.orderProcessorFactory = orderProcessorFactory;
    }

    @Override
    public void process(Order order) {
        System.out.println("OrderProcessorAdapter iniciado para pedido: " + order.getOrderId());
        orderProcessorFactory
                .getProcessor(order.getType().toString())
                .processEvent(order);
    }
}
