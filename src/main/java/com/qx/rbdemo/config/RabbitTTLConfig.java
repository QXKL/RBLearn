// TTL队列配置
package com.qx.rbdemo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitTTLConfig {

    @Bean
    public Queue ttlQueue() {
        return QueueBuilder
                .durable("ttl_queue")
                .ttl(3000) // 设置队列消息过期时间为3秒
                .deadLetterExchange("dead_exchange")    // 这里复用DLX教学里面的配置
                .deadLetterRoutingKey("dead")
                .build();
    }
}
