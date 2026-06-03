// Prefetch
package com.qx.rbdemo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitPrefetchConfig {
    // 这一节需要配合yml里面的prefetch: 1 和 测试用例使用.自行注释分两次测试
    @Bean
    public Queue QueueWithNoPrefetch() {
        return new Queue("queue_with_no_prefetch", true);
    }

    @Bean
    public Queue QueueWithPrefetch() {
        return new Queue("queue_with_prefetch", true);
    }
}
