package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RB2Test {
    @Autowired
    RBSender sender;

    @Test
    public void testTwoConsumer() throws InterruptedException {
        for (int i = 1; i <= 20; i++) {
            sender.two_consumer_send("第" + i + "条消息");
        }
    }
}
