package com.erickalandev.kafka_order_event.domain.model.valueobject;

import java.math.BigDecimal;
import java.util.Objects;

public class Price {

    private final BigDecimal value;

    public Price(BigDecimal value) {
        if (value == null || value.signum() < 0) {
           throw new IllegalArgumentException("price cant be null and must be positive");
        }
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Price add(Price other) {
        return new Price(this.value.add(other.value));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Price)) return false;
        Price price = (Price) o;
        return Objects.equals(value, price.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
