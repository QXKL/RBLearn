// 基础教学配置
package com.qx.rbdemo.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // ==============================================
    // 基础队列(竞争队列)
    // ==============================================

    // 配置队列
    @Bean
    public Queue myQueue() {
        // 参数：name, durable（是否持久化）, exclusive（是否独占）, autoDelete（是否自动删除）
        return new Queue("hello", true);
    }

    @Bean
    public Queue twoConsumerQueue() {
        // 用来测试两个消费者的; 变量名和队列名尽可能一样
        return new Queue("two_consumer_queue", true);
    }

    // ==============================================
    // 广播
    // ==============================================

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange("broadcast_exchange", true, false);
    }

    @Bean
    public Queue broadcastQueueA() {
        return new Queue("broadcast_queue_A", true);
    }

    @Bean
    public Queue broadcastQueueB() {
        return new Queue("broadcast_queue_B", true);
    }

    @Bean
    public Binding bindingA(FanoutExchange fanoutExchange, Queue broadcastQueueA) {
        return BindingBuilder.bind(broadcastQueueA).to(fanoutExchange);
    }

    @Bean
    public Binding bindingB(FanoutExchange fanoutExchange, Queue broadcastQueueB) {
        return BindingBuilder.bind(broadcastQueueB).to(fanoutExchange);
    }

    // ==============================================
    // 路由
    // ==============================================
    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange("direct_exchange", true, false);
    }

    @Bean
    public Queue directQueueA() {
        return new Queue("direct_info_queue", true);
    }

    @Bean
    public Queue directQueueB() {
        return new Queue("direct_error_queue", true);
    }

    @Bean
    public Binding bindingDirectA(DirectExchange directExchange, Queue directQueueA) {
        return BindingBuilder.bind(directQueueA).to(directExchange).with("info");
    }

    @Bean
    public Binding bindingDirectB(DirectExchange directExchange, Queue directQueueB) {
        return BindingBuilder.bind(directQueueB).to(directExchange).with("error");
    }

    // ==============================================
    // Topic Exchange（通配符路由）
    // ==============================================
    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange("topic_exchange", true, false);
    }

    @Bean
    public Queue UserQueue() {
        return new Queue("topic_user_queue", true);
    }

    @Bean
    public Queue OrderQueue() {
        return new Queue("topic_order_queue", true);
    }

    // xx.#是全部匹配; xx.*是单个匹配
    @Bean
    public Binding bindingTopicUser(TopicExchange topicExchange, Queue UserQueue) {
        return BindingBuilder.bind(UserQueue).to(topicExchange).with("user.#");
    }

    @Bean
    public Binding bindingTopicOrder(TopicExchange topicExchange, Queue OrderQueue) {
        return BindingBuilder.bind(OrderQueue).to(topicExchange).with("order.#");
    }
}
