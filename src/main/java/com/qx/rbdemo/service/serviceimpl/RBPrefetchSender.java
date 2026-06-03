package com.qx.rbdemo.service.serviceimpl;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RBPrefetchSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void WithNoPrefetchSend() {
        for (int i = 0; i < 10; i++) {
            rabbitTemplate.convertAndSend("queue_with_no_prefetch", "123");
        }
    }

    public void WithPrefetchSend() {
        for (int i = 0; i < 10; i++) {
            rabbitTemplate.convertAndSend("queue_with_prefetch", "123");
        }
    }
}
