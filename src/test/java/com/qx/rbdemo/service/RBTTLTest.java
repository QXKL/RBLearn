package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBDLXSender;
import com.qx.rbdemo.service.serviceimpl.RBTTLSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBTTLTest {

    @Autowired
    private RBTTLSender sender;

    @Test
    public void testTTL() throws InterruptedException {
        sender.send("TTL测试消息");
        Thread.sleep(5000);
    }

}
