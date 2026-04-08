package com.erickalandev.kafka_order_event.adapters.outbound.persistence.repository;

import com.erickalandev.kafka_order_event.adapters.outbound.persistence.entity.OutboxEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutboxEventRepository extends JpaRepository<OutboxEventEntity, Long> {

    List<OutboxEventEntity> findByProcessedFalse();
}
