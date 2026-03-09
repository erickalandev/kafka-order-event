package com.erickalandev.kafka_order_event.controller;

import com.erickalandev.kafka_order_event.event.OrderEvent;
import com.erickalandev.kafka_order_event.inversiondependy.OrderService;
import com.erickalandev.kafka_order_event.producer.OrderProduce;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProduce orderProduce;

    private final OrderService orderService;

    public OrderController(OrderProduce orderProduce, OrderService orderService) {
        this.orderProduce = orderProduce;
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderEvent event) {
        orderProduce.sendOrderEvent(event);

        System.out.println("Evento enviado: " + event);
        return "Order event sent to kafka!";
    }

    @GetMapping
    public String findAll() {
        return orderService.findAll();
    }
}
