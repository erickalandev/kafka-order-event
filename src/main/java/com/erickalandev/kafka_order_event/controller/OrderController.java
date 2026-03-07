package com.erickalandev.kafka_order_event.controller;

import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.service.OrderProduce;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProduce orderProduce;

    public OrderController(OrderProduce orderProduce) {
        this.orderProduce = orderProduce;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderEvent event) {
        orderProduce.sendOrderEvent(event);

        System.out.println("Evento enviado: " + event);
        return "Order event sent to kafka!";
    }
}
