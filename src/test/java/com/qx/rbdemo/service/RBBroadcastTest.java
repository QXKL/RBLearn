package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBReceiver;
import com.qx.rbdemo.service.serviceimpl.RBSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBBroadcastTest {
    @Autowired
    private RBSender sender;

    @Test
    public void broadcastTest() {
        sender.broadcast_send("广播消息");
    }

    @Test
    void testBroadcast() throws Exception {

        for (int i = 1; i <= 5; i++) {
            sender.broadcast_send("广播消息-" + i);
        }

        Thread.sleep(2000);
    }
}
