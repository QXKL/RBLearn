package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBDLXSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBDLXTest {
    @Autowired
    private RBDLXSender sender;

    @Test
    public void testDLX() throws InterruptedException {
        sender.sendToNormal("订单处理失败消息");
        Thread.sleep(3000);
    }
}
