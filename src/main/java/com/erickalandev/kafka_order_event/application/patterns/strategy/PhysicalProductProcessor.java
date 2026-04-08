package com.erickalandev.kafka_order_event.application.patterns.strategy;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.application.idempotency.IdempotencyService;
import com.erickalandev.kafka_order_event.application.patterns.template.AbstractOrderProcessor;
import org.springframework.stereotype.Component;

/*
 * Quando estende o AbstractOrderProcessor já existe um conjunto de regras
 * que nao precisaria repetir para outras classes que iria surgir
 * por exemplo buscar se o pedido ja foi enviado, validar se o id ta nulo...
 * só precisaria implementar a regra do process
 * com isso lá na classe ORderConsume não vai precisar dos caras que estao comentado
 * pois ja esta nessa class AbstractOrderProcessor
*/
@Component("physical")
public class PhysicalProductProcessor extends AbstractOrderProcessor {

    protected PhysicalProductProcessor(IdempotencyService idempotencyService) {
        super(idempotencyService);
    }

    @Override
    public void process(Order orderEvent) {
        System.out.println("📦 Processando produto físico");

        System.out.println("OrderId: " + orderEvent.getOrderId());
        System.out.println("Gerando envio para produto físico");
    }
}
