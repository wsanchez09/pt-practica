package com.devsu.ms_clientes_movimientos.infrastructure.messaging;

import java.util.Map;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.DefaultJacksonJavaTypeMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.rabbit.enabled", havingValue = "true", matchIfMissing = true)
public class RabbitConfig {

    public static final String CLIENTES_QUEUE = "clientes.events";

    @Bean
    public Queue clientesQueue() {
        return new Queue(CLIENTES_QUEUE, true);
    }

    @Bean
    public JacksonJsonMessageConverter jacksonJsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultJacksonJavaTypeMapper typeMapper = new DefaultJacksonJavaTypeMapper();
        typeMapper.setTrustedPackages("com.devsu.ms_clientes_personas.infrastructure.messaging",
                "com.devsu.ms_clientes_movimientos.infrastructure.messaging");
        typeMapper.setIdClassMapping(Map.of(
                "com.devsu.ms_clientes_personas.infrastructure.messaging.ClienteEvent",
                ClienteEvent.class));
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }
}
