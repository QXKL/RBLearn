package com.qx.rbdemo.service.serviceimpl;

import com.rabbitmq.client.Channel;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Data
@Slf4j
@Component
public class RBDLXReceiver {

    @RabbitListener(queues = "normal_queue")
    public void receiveNormal(String msg, Channel channel, Message message) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        try {
            log.info("[正常队列] 收到消息：{}", msg);

            int i = 1 / 0;

            channel.basicAck(tag, false);
        } catch (Exception e) {
            log.error("[正常队列] 消费失败，拒绝消息，进入死信队列");
            channel.basicNack(tag, false, false);   // 第三个参数选择false，会被扔到死信队列
        }
    }

    @RabbitListener(queues = "dead_queue")
    public void receiveDead(String msg) {
        log.warn("[死信队列] 收到死信消息: {}", msg);
    }
}
