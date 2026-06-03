package com.qx.rbdemo.service.serviceimpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RBConfirmReceiver {

    @RabbitListener(queues = "confirm_queue")
    public void receive(String msg) {
        log.info("[Consumer] 收到消息：{}", msg);
    }
}