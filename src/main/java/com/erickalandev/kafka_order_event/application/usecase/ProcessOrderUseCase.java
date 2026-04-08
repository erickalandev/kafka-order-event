package com.erickalandev.kafka_order_event.application.usecase;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.domain.ports.inbound.ProcessOrderPort;
import com.erickalandev.kafka_order_event.domain.ports.outbound.OrderProcessorPort;
import org.springframework.stereotype.Service;

@Service
public class ProcessOrderUseCase implements ProcessOrderPort {

    private final OrderProcessorPort orderProcessorPort;

    public ProcessOrderUseCase(OrderProcessorPort orderProcessorPort) {
        this.orderProcessorPort = orderProcessorPort;
    }

    @Override
    public void process(Order order) {
        System.out.println("UseCase iniciado para pedido: " + order.getOrderId());
        if (!order.canBeProcessed()) {
            throw new RuntimeException("Order cannot be processed");
        }
        orderProcessorPort.process(order);
    }
}
