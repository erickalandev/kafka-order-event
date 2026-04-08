package com.erickalandev.kafka_order_event.adapters.inbound.consumer;

import com.erickalandev.kafka_order_event.config.KafkaTopics;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderDLTConsumer {

    @KafkaListener(topics = KafkaTopics.ORDER_DLT, groupId = "order-dlt-group")
    public void consumeDLT(OrderEvent event) {
        System.out.println("⚠️ EVENTO ENVIADO PARA DLT");
        System.out.println("OrderId: " + event.getOrderId());
        System.out.println("Produto: " + event.getProduct());
        System.out.println("Preço: " + event.getPrice());

        // Aqui normalmente fazemos:
        // 1️⃣ log estruturado
        // 2️⃣ alerta
        // 3️⃣ salvar em banco
    }
}
