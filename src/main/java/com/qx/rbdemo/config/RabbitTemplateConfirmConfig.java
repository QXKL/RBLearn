package com.qx.rbdemo.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class RabbitTemplateConfirmConfig {

    // 这样子是全局配置，只要项目里面定义的变量名为 rabbitTemplate 的RabbitTemplate类变量，都会受到此配置影响
    // 可以用不同变量名进行单独配置，比如orderRabbitTemplate、userRabbitTemplate之类的
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostConstruct
    public void init() {

        // 实际项目里不会这样写。会用传入的CorrelationData区分是哪个业务爆炸了
        rabbitTemplate.setConfirmCallback((correlationData, ack, cause) -> {
            if (ack) {
                log.info("[Confirm] 消息成功到达 Exchange, correlationData: {}", correlationData);
            } else {
                log.error("[Confirm] 消息未能到达 Exchange, cause: {}", cause);
            }
        });

        rabbitTemplate.setReturnsCallback(returned -> {
            log.error("[Return] 消息到达 Exchange，但没有路由到 Queue");
            log.error("[Return] exchange: {}", returned.getExchange());
            log.error("[Return] routingKey: {}", returned.getRoutingKey());
            log.error("[Return] replyCode: {}", returned.getReplyCode());
            log.error("[Return] replyText: {}", returned.getReplyText());
            log.error("[Return] message: {}", new String(returned.getMessage().getBody()));
        });
    }
}
