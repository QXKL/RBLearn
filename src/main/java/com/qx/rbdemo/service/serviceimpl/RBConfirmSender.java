package com.qx.rbdemo.service.serviceimpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class RBConfirmSender {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendSuccess(String msg) {
        // 这里correlationData采取随机值。但是在实际业务中，需要明确定义，以便区分是哪个业务出错了
        // 也可以用 业务Id(如 orderId) 来定义correlationData。可以在数据库中查找对应的业务
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

        rabbitTemplate.convertAndSend(
                "confirm_exchange",
                "confirm_key",
                msg,
                correlationData
        );

        log.info("[Confirm] 发送消息成功: {}", msg);
    }

    public void sendToWrongExchange(String msg) {
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

        rabbitTemplate.convertAndSend(
                "not_exist_exchange",
                "confirm_key",
                msg,
                correlationData
        );

        log.info("[发送至错误Exchange] 已发送：{}", msg);
    }

    public void sendToWrongRoutingKey(String msg) {
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

        rabbitTemplate.convertAndSend(
                "confirm_exchange",
                "wrong_key",
                msg,
                correlationData
        );

        log.info("[错误RoutingKey实验] 已发送：{}", msg);
    }
}
