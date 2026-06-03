package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBConfirmSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RBConfirmTest {

    @Autowired
    private RBConfirmSender sender;

    @Test
    void testSuccess() throws InterruptedException {
        sender.sendSuccess("正常消息");
        Thread.sleep(3000);
    }

    @Test
    void testWrongExchange() throws InterruptedException {
        sender.sendToWrongExchange("发送到不存在的交换机");
        Thread.sleep(3000);
    }

    @Test
    void testWrongRoutingKey() throws InterruptedException {
        sender.sendToWrongRoutingKey("发送到不存在的routingKey");
        Thread.sleep(3000);
    }
}