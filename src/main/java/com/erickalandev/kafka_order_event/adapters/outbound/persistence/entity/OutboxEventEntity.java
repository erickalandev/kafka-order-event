package com.erickalandev.kafka_order_event.adapters.outbound.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "outbox_events")
@Data
@NoArgsConstructor
public class OutboxEventEntity {

    @Id
    @GeneratedValue
    private Long id;

    private String aggregateId;

    private String type;

    private String payload;

    private boolean processed;


}
