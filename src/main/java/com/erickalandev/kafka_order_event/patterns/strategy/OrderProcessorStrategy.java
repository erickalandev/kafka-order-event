package com.erickalandev.kafka_order_event.patterns.strategy;

import com.erickalandev.kafka_order_event.event.OrderEvent;

public interface OrderProcessorStrategy {
    void process(OrderEvent orderEvent);
}
