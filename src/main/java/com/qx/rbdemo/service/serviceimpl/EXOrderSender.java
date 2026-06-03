package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class EXOrderSender {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void createOrder(long id) {
        log.info("用户创建订单，订单id: {}", id);
        rabbitTemplate.convertAndSend("ex_order_exchange", "ex_order", id);
    }
}
