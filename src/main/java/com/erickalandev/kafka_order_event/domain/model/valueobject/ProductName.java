package com.erickalandev.kafka_order_event.domain.model.valueobject;

import java.util.Objects;

public class ProductName {

    private final String value;

    public ProductName(String value) {
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("productName cannot be null or empty");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductName)) return false;
        ProductName productName = (ProductName) o;
        return Objects.equals(value, productName.value);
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
