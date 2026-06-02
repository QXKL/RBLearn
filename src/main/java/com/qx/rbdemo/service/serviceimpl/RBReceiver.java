// 基础教学
package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class RBReceiver {
    private int counter = 0;

    // ==============================================
    // 基础队列(竞争队列)
    // ==============================================
    @RabbitListener(queues = "hello")
    public void receive(String message) {
        log.info("收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
        work();
    }

    @RabbitListener(queues = "two_consumer_queue")
    public void receiveA(String message) {
        log.info("ConsumerA" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    @RabbitListener(queues = "two_consumer_queue")
    public void receiveB(String message) {
        log.info("ConsumerB" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    // ==============================================
    // 广播
    // ==============================================

    @RabbitListener(queues = "broadcast_queue_A")
    public void broadcast_receiver_A(String message) {
        log.info("broadcast_receiver_A" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    @RabbitListener(queues = "broadcast_queue_B")
    public void broadcast_receiver_B(String message) {
        log.info("broadcast_receiver_B" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    // ==============================================
    // 路由
    // ==============================================

    @RabbitListener(queues = "direct_info_queue")
    public void direct_receiver_info(String message) {
        log.info("direct_receiver_info" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    @RabbitListener(queues = "direct_error_queue")
    public void direct_receiver_err(String message) {
        log.info("direct_receiver_err" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    // ==============================================
    // Topic Exchange（通配符路由）
    // ==============================================

    @RabbitListener(queues = "topic_user_queue")
    public void topic_receiver_user(String message) {
        log.info("topic_receiver_user" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    @RabbitListener(queues = "topic_order_queue")
    public void topic_receiver_order(String message) {
        log.info("topic_receiver_order" + "收到消息：{}，当前线程：{}", message, Thread.currentThread().getName());
    }

    // ==============================================
    // 其它函数
    // ==============================================

    public void work() {
        counter++;
        log.info("I work，当前线程：{}", Thread.currentThread().getName());
        log.info("counter：{}", counter);
    }
}