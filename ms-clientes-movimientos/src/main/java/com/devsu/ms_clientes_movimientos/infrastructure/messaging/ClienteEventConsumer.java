package com.devsu.ms_clientes_movimientos.infrastructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.ClienteReplicaEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.ClienteReplicaJpaRepository;

@Component
@ConditionalOnProperty(name = "app.rabbit.enabled", havingValue = "true", matchIfMissing = true)
public class ClienteEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(ClienteEventConsumer.class);

    private final ClienteReplicaJpaRepository clienteReplicaJpaRepository;

    public ClienteEventConsumer(ClienteReplicaJpaRepository clienteReplicaJpaRepository) {
        this.clienteReplicaJpaRepository = clienteReplicaJpaRepository;
    }

    @RabbitListener(queues = RabbitConfig.CLIENTES_QUEUE)
    public void onClienteEvent(ClienteEvent event) {
        if (event == null || event.clienteId() == null) {
            log.warn("Evento de cliente invalido recibido: {}", event);
            return;
        }

        ClienteReplicaEntity entity = clienteReplicaJpaRepository.findByClienteId(event.clienteId())
                .orElseGet(ClienteReplicaEntity::new);
        entity.setClienteId(event.clienteId());
        entity.setNombre(event.nombre());
        entity.setIdentificacion(event.identificacion());
        entity.setEstado(event.estado());

        clienteReplicaJpaRepository.save(entity);
        log.info("Replica de cliente sincronizada clienteId={} evento={}", event.clienteId(), event.tipoEvento());
    }
}
