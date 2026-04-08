package com.erickalandev.kafka_order_event.domain.ports.inbound;

import com.erickalandev.kafka_order_event.domain.model.Order;

/* Porta de entrada da aplicação */
public interface ProcessOrderPort {

    void process(Order order);
}
