package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class RBAckNackSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendErrQueue(String msg) {
        rabbitTemplate.convertAndSend("errQueue", msg);
    }

    public void sendACKQueue(String msg) {
        rabbitTemplate.convertAndSend("ack_queue", msg);
    }

    public void sendNoACKQueue(String msg) {
        rabbitTemplate.convertAndSend("no_ack_queue", msg);
    }

    public void sendNackQueue(String msg) {
        rabbitTemplate.convertAndSend("nack_queue", msg);
    }

    public void sendNackAndCountQueue(String msg) {
        rabbitTemplate.convertAndSend("nack_count_queue", msg);
    }
}
