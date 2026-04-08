package com.erickalandev.kafka_order_event.adapters.outbound.producer;

import com.erickalandev.kafka_order_event.config.KafkaTopics;
import com.erickalandev.kafka_order_event.event.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProduce {

    /*
     * O KafkaTemplate é a classe do Spring for Apache Kafka responsável por enviar mensagens para o Kafka.
     */
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderProduce(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /* Esse método recebe o evento que queremos enviar.
    * kafkaTemplate.send(KafkaTopics.ORDER_TOPIC, orderEvent) manda os eventos de forma aleatoria
    * kafkaTemplate.send(KafkaTopics.ORDER_TOPIC, orderEvent.getOrderId(), orderEvent) garante uma ordem dentro da partição atraves do orderId
    */
    public void sendOrderEvent(OrderEvent orderEvent) {
        kafkaTemplate.send(KafkaTopics.ORDER_TOPIC, orderEvent.getOrderId(), orderEvent)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Mensagem enviada com sucesso!");

                        System.out.println("Topic: " + result.getRecordMetadata().topic());
                        System.out.println("Partition: " + result.getRecordMetadata().partition());
                        System.out.println("Offset: " + result.getRecordMetadata().offset());
                    } else {
                        System.out.println("Erro ao enviar mensagem para o kafka");
                        ex.printStackTrace();
                    }
                });
    }
}
