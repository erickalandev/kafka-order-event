package com.erickalandev.kafka_order_event.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * Classe que cria automaticamente um topico
 */
@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic orderTopic() {
        return new NewTopic(
                KafkaTopics.ORDER_TOPIC,
                3,
                (short) 1
        );
    }
}
