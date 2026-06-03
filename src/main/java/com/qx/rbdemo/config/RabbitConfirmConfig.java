package com.qx.rbdemo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfirmConfig {

    @Bean
    public DirectExchange confirmExchange() {
        return new DirectExchange("confirm_exchange",true,false);
    }

    @Bean
    public Queue confirmQueue() {
        return new Queue("confirm_queue",true);
    }

    @Bean
    public Binding confirmBinding() {
        return BindingBuilder
                .bind(confirmQueue())
                .to(confirmExchange())
                .with("confirm_key");
    }
}
