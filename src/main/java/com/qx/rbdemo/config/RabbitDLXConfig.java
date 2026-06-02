// DLX死信队列配置
package com.qx.rbdemo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitDLXConfig {

    @Bean
    public DirectExchange normalExchange() {
        return new DirectExchange("normal_exchange");
    }

    @Bean
    public DirectExchange deadExchange() {
        return new DirectExchange("dead_exchange");
    }

    // normal_queue 里被拒绝且不重新入队的消息会转发到 dead_exchange，routingKey 是 dead。
    @Bean
    public Queue normalQueue() {
        return QueueBuilder.durable("normal_queue")
                .deadLetterExchange("dead_exchange")
                .deadLetterRoutingKey("dead")
                .build();
    }

    @Bean
    public Queue deadQueue() {
        return QueueBuilder.durable("dead_queue")
                .build();
    }

    @Bean
    public Binding normalBinding() {
        return BindingBuilder
                .bind(normalQueue())
                .to(normalExchange())
                .with("normal");
    }

    @Bean
    public Binding deadBinding() {
        return BindingBuilder
                .bind(deadQueue())
                .to(deadExchange())
                .with("dead");
    }

}
