package com.erickalandev.kafka_order_event.adapters.inbound.consumer;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.domain.model.valueobject.OrderId;
import com.erickalandev.kafka_order_event.domain.model.valueobject.Price;
import com.erickalandev.kafka_order_event.domain.model.valueobject.ProductName;
import com.erickalandev.kafka_order_event.domain.model.valueobject.ProductType;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class OrderMapperEvent {

    public Order toDomain(OrderEvent event) {
        return new Order(
                new OrderId(event.getOrderId()),
                new ProductName(event.getProduct()),
                new Price(BigDecimal.valueOf(event.getPrice())),
                ProductType.valueOf(event.getType()));
    }
}
