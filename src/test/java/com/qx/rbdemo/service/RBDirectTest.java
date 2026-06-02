package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBDirectTest {
    @Autowired
    private RBSender sender;

    @Test
    public void testDirectExchange() throws InterruptedException {
        sender.direct_send("error", "系统异常");
        sender.direct_send("info", "普通日志");
        sender.direct_send("error", "数据库连接失败");
        sender.direct_send("info", "用户登录成功");

        Thread.sleep(2000);
    }
}
