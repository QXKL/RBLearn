package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBReceiver;
import com.qx.rbdemo.service.serviceimpl.RBSender;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBTest {
    @Autowired
    private RBSender sender;
    @Autowired
    private RBReceiver receiver;

    @Test
    public void testSendMessage() throws InterruptedException {
        // 发送测试消息
        String message = "Hello RabbitMQ - " + System.currentTimeMillis();
        sender.send(message);

        // 等待一下，确保消费者有时间处理消息
        // 因为消费是异步的，不加等待可能看不到消费日志
        Thread.sleep(1000);

        System.out.println("测试执行完成");
    }

    @Test
    public void testSendMultipleMessages() throws InterruptedException {
        // 批量发送10条消息
        for (int i = 1; i <= 20; i++) {
            sender.send("第" + i + "条消息");
            Thread.sleep(50);
        }

        Thread.sleep(2000);
        System.out.println("批量发送完成");

        Thread.sleep(1000);
        int i = receiver.getCounter();
        System.out.println("检查counter: " + i);
    }
}
