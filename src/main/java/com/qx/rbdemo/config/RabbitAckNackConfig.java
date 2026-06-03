package com.qx.rbdemo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitAckNackConfig {

    @Bean
    public Queue ErrQueue() {
        return new Queue("errQueue");
    }

    @Bean
    public Queue ACKQueue() {
        return new Queue("ack_queue");
    }

    @Bean
    public Queue NoACKQueue() {
        return new Queue("no_ack_queue");
    }

    @Bean
    public Queue NackQueue() {
        return new Queue("nack_queue");
    }

    @Bean
    public Queue NackAndCountQueue() {
        return new Queue("nack_count_queue");
    }
}
