package com.devsu.ms_clientes_personas.infrastructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_personas.domain.entities.Cliente;

@Component
@ConditionalOnProperty(name = "app.rabbit.enabled", havingValue = "true", matchIfMissing = true)
public class ClienteEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(ClienteEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    public ClienteEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishClienteEvent(Cliente cliente, String tipoEvento) {
        ClienteEvent event = new ClienteEvent(
                cliente.getClienteId(),
                cliente.getNombre(),
                cliente.getIdentificacion(),
                cliente.isEstado(),
                tipoEvento);
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.CLIENTES_QUEUE, event);
            log.info("Evento {} publicado para clienteId={}", tipoEvento, cliente.getClienteId());
        } catch (Exception ex) {
            // No romper la transaccion local por falla de mensajeria; se registra para seguimiento.
            log.error("No se pudo publicar evento {} para clienteId={}: {}", tipoEvento, cliente.getClienteId(), ex.getMessage());
        }
    }
}
