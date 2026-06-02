// 基础教学
package com.qx.rbdemo.service.serviceimpl;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RBSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    // ==============================================
    // 基础队列(竞争队列)
    // ==============================================

    public void send(String message) {
        rabbitTemplate.convertAndSend("hello", message);
    }

    public void two_consumer_send(String message) {
        rabbitTemplate.convertAndSend("two_consumer_queue", message);
        System.out.println("发送消息：" + message);
    }

    // ==============================================
    // 广播
    // ==============================================

    public void broadcast_send(String message) {
        rabbitTemplate.convertAndSend("broadcast_exchange", "", message);
    }

    // ==============================================
    // 路由
    // ==============================================

    public void direct_send(String routingKey, String message) {
        rabbitTemplate.convertAndSend("direct_exchange", routingKey, message);
        System.out.println("Direct发送：" + routingKey + " -> " + message);
    }

    public void direct_send_info(String message) {
        direct_send("info", message);
    }

    public void direct_send_err(String message) {
        direct_send("error", message);
    }

    // ==============================================
    // Topic Exchange（通配符路由）
    // ==============================================

    public void topic_send(String topicKey, String message) {
        rabbitTemplate.convertAndSend("topic_exchange", topicKey, message);
        System.out.println("Topic发送：" + topicKey + " -> " + message);
    }

    public void topic_send_user(String topicLowKey, String message) {
        topic_send("user." + topicLowKey, message);
    }

    public void topic_send_order(String topicLowKey, String message) {
        topic_send("order." + topicLowKey, message);
    }
}
