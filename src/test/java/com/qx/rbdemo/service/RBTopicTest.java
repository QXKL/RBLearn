package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBTopicTest {
    @Autowired
    private RBSender sender;

    @Test
    public void test() {
        sender.topic_send_user("login", "hello");
        sender.topic_send_user("logout", "bey");

        sender.topic_send_order("pay", "pay 2$");
        sender.topic_send_order("cancel", "return 2$");
    }
}
