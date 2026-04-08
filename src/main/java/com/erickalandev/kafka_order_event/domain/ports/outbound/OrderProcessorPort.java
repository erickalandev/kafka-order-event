package com.erickalandev.kafka_order_event.domain.ports.outbound;

import com.erickalandev.kafka_order_event.domain.model.Order;

public interface OrderProcessorPort {
    void process(Order event);
}
