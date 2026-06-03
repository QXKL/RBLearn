package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.EXOrderSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EXOrderTest {
    @Autowired
    private EXOrderSender sender;

    @Test
    public void test() throws InterruptedException {
        sender.createOrder(1L);
        Thread.sleep(7000);
    }
}
