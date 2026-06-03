package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBPrefetchSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBPrefetchTest {

    @Autowired
    private RBPrefetchSender sender;

//    @Test
//    public void testNoPrefetch() throws InterruptedException {
//        sender.WithNoPrefetchSend();
//
//        Thread.sleep(15000);
//    }

    @Test
    public void testPrefetch() throws InterruptedException {
        sender.WithPrefetchSend();

        Thread.sleep(15000);
    }
}