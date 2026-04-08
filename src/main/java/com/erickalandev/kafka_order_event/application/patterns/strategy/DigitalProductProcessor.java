package com.erickalandev.kafka_order_event.application.patterns.strategy;

import com.erickalandev.kafka_order_event.domain.model.Order;
import com.erickalandev.kafka_order_event.application.idempotency.IdempotencyService;
import com.erickalandev.kafka_order_event.application.patterns.template.AbstractOrderProcessor;
import org.springframework.stereotype.Component;

/*
 * o problema da interface OrderProcessorStrategy era que ela só tinha
 * que obrigar todas as strategies a ter um metodo process.
 * Ja o AbstractOrderProcessor ele contem o conjunto de regras que
 * os consumers iriam ter se aplicasse qualquer strategy, ou seja, iria
 * ficar toda regra de negocio no consumer ao inves de so enviar.
 * por isso foi criado a classe abstrata e colocado toda a regra lá
 * e nao ter que repetir codigo nas strategies ou deixar o consumer fazer tudo
 */
@Component("digital")
public class DigitalProductProcessor extends AbstractOrderProcessor  { //implements OrderProcessorStrategy

    protected DigitalProductProcessor(IdempotencyService idempotencyService) {
        super(idempotencyService);
    }

    @Override
    public void process(Order orderEvent) {
        System.out.println("📦 Processando produto digital");

        System.out.println("OrderId: " + orderEvent.getOrderId());
        System.out.println("Gerando link de download");
    }
}
