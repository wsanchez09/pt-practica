package com.devsu.ms_clientes_movimientos.infrastructure.messaging;

import java.util.Map;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String CLIENTES_QUEUE = "clientes.events";

    @Bean
    public Queue clientesQueue() {
        return new Queue(CLIENTES_QUEUE, true);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.setTrustedPackages("com.devsu.ms_clientes_personas.infrastructure.messaging",
                "com.devsu.ms_clientes_movimientos.infrastructure.messaging");
        typeMapper.setIdClassMapping(Map.of(
                "com.devsu.ms_clientes_personas.infrastructure.messaging.ClienteEvent",
                ClienteEvent.class));
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }
}
