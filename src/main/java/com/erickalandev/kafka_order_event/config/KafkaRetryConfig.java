package com.erickalandev.kafka_order_event.config;

import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

/*
 * Classe DLQ. Responsavel por salvar os eventos de erro,
 * caso houver alguma intermitencia durante o envio.
 */
@Configuration
public class KafkaRetryConfig {

    @Bean
    public DefaultErrorHandler errorHandler(KafkaTemplate<Object, Object> kafkaTemplate) {
        DeadLetterPublishingRecoverer recoverer =
                new DeadLetterPublishingRecoverer(
                        kafkaTemplate,
                        (record, ex) -> record.topic().equals(KafkaTopics.ORDER_TOPIC)
                        ? new TopicPartition(KafkaTopics.ORDER_DLT, record.partition())
                        : null
                );
        FixedBackOff backOff = new FixedBackOff(3000L, 3);
        return new DefaultErrorHandler(recoverer, backOff);
    }
}
