package com.erickalandev.kafka_order_event.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/*
 * Classe que será enviada com as informações do evento para o kafka
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private String orderId;
    private String product;
    private double price;
    private String type;
}
