package com.erickalandev.kafka_order_event.adapters.inbound.rest;

import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.adapters.outbound.producer.OrderProduce;
import org.springframework.web.bind.annotation.*;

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
