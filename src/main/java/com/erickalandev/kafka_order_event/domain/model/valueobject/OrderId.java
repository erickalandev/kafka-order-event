package com.erickalandev.kafka_order_event.domain.model.valueobject;

import java.util.Objects;

public class OrderId {

    private final String value;

    public OrderId(String value) {
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("orderId cannot be null or empty");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderId)) return false;
        OrderId orderId = (OrderId) o;
        return Objects.equals(value, orderId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
