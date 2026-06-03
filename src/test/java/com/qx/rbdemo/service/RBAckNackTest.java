package com.qx.rbdemo.service;

import com.qx.rbdemo.service.serviceimpl.RBAckNackSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RBAckNackTest {
    @Autowired
    private RBAckNackSender errSender;

    @Test
    public void errSender() throws InterruptedException {
        errSender.sendErrQueue("err");
    }

    @Test
    public void ACKSender() throws InterruptedException {
        errSender.sendACKQueue("err");
    }

    @Test
    public void NoACKSender() throws InterruptedException {
        errSender.sendNoACKQueue("err");
    }

    @Test
    public void NackSender() throws InterruptedException {
        errSender.sendNackQueue("err");
    }

    @Test
    public void NackAndCountSender() throws InterruptedException {
        errSender.sendNackAndCountQueue("err");
    }
}
