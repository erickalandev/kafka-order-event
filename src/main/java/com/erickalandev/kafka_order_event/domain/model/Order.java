package com.erickalandev.kafka_order_event.domain.model;

import com.erickalandev.kafka_order_event.domain.model.valueobject.OrderId;
import com.erickalandev.kafka_order_event.domain.model.valueobject.Price;
import com.erickalandev.kafka_order_event.domain.model.valueobject.ProductName;
import com.erickalandev.kafka_order_event.domain.model.valueobject.ProductType;

import java.math.BigDecimal;

public class Order {

    private OrderId orderId;
    private ProductName productName;
    private Price price;
    private ProductType type;

    public Order() {
    }

    public Order(OrderId orderId, ProductName product, Price price, ProductType type) {
        this.orderId = orderId;
        this.productName = product;
        this.price = price;
        this.type = type;
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public ProductName getProductName() {
        return productName;
    }

    public Price getPrice() {
        return price;
    }

    public ProductType getType() {
        return type;
    }

    public boolean isDigital() {
        return ProductType.DIGITAL.equals(type);
    }

    public boolean isPhysical() {
        return ProductType.FISICO.equals(type);
    }

    public boolean canBeProcessed() {
        return price.getValue().doubleValue() > 0;
    }
}
