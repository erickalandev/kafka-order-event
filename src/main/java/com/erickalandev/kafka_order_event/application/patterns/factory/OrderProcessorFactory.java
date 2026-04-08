package com.erickalandev.kafka_order_event.application.patterns.factory;

import com.erickalandev.kafka_order_event.application.patterns.template.AbstractOrderProcessor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderProcessorFactory {

    private final Map<String, AbstractOrderProcessor> strategies;

    public OrderProcessorFactory(Map<String, AbstractOrderProcessor> strategies) {
        this.strategies = strategies;
    }

    public AbstractOrderProcessor getProcessor(String type) {
        AbstractOrderProcessor strategy = strategies.get(type);
        if(strategy == null) {
            throw new RuntimeException("Tipo de produto nao encontrado: " + type);
        }
        return strategy;
    }
}
