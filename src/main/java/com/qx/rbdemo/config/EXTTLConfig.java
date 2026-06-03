// ex
package com.qx.rbdemo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 作业内容：模仿电商平台订单过期
 */
@Configuration
public class EXTTLConfig {

    // ==============================================
    // 死信配置
    // ==============================================

    // 死信队列
    @Bean
    public Queue exDeadQueue() {
        // 这里选择不持久化，避免影响教学队列
        // 非持久化 (durable=false), 独占 (exclusive=true), 非自动删除 (autoDelete=false)
        // 但是这里遇到一个很奇怪的问题，f,t,t 的组合也不成功。
        // 所以还是换回t
        return new Queue("ex_dead_order_queue", true);
    }

    // 死信交换机
    @Bean
    public DirectExchange exDeadExchange() {
        return new DirectExchange("ex_dead_exchange");
    }

    // 队列绑定交换机
    @Bean
    public Binding exDeadBinding() {
        return BindingBuilder
                .bind(exDeadQueue())
                .to(exDeadExchange())
                .with("ex_dead");
    }

    // ==============================================
    // TTL配置
    // ==============================================

    @Bean
    public Queue OrderTTLQueue() {
        return QueueBuilder
                .durable("ex_order_ttl_queue")
                .ttl(10000) // 设定订单过期时间为10s
                .deadLetterExchange("ex_dead_exchange")
                .deadLetterRoutingKey("ex_dead")
                .build();
    }

    // 下面的交换机和绑定，理论上来说，不加也行。但是为了贴合实际生产环境，还是加上了
    // 同样的，发送端也进行了修改。如果运行时遇到报错，可以考虑现在控制面板将order队列删除
    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange("ex_order_exchange");
    }

    @Bean
    public Binding orderBinding() {
        return BindingBuilder
                .bind(OrderTTLQueue())
                .to(orderExchange())
                .with("ex_order.#");
    }
}
