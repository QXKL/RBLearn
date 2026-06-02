package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class RBDLXSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;


    public void sendToNormal(String msg) {
        rabbitTemplate.convertAndSend(
                "normal_exchange",
                "normal",
                msg
        );

        System.out.println("发送到 normal_queue：" + msg);
    }
}
