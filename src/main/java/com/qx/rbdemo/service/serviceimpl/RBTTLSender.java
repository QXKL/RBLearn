package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class RBTTLSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    // 这个就是测试过期的，所以没有接收者
    public void send(String msg) {
        log.info("发送消息：{}. 请等待十秒过期", msg);
        rabbitTemplate.convertAndSend("ttl_queue", msg);
    }
}
