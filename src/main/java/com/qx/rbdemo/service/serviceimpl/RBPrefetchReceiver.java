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
public class RBPrefetchReceiver {

    @RabbitListener(queues = "queue_with_no_prefetch")
    public void receive_A(String msg, Channel channel, Message message) throws InterruptedException, IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("ConsumerA" + "收到消息：{}", msg);

        Thread.sleep(3000);

        channel.basicAck(tag, false);
    }

    @RabbitListener(queues = "queue_with_no_prefetch")
    public void receive_B(String msg, Channel channel, Message message) throws InterruptedException, IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("ConsumerB" + "收到消息：{}", msg);

        // 模拟业务处理时间
        Thread.sleep(1);

        channel.basicAck(tag, false);
    }

    @RabbitListener(queues = "queue_with_prefetch")
    public void receiveWithACK_A(String msg, Channel channel, Message message) throws InterruptedException, IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("ConsumerA" + "收到消息：{}", msg);

        // 模拟业务处理时间(长)
        Thread.sleep(3000);

        channel.basicAck(tag, false);
    }

    @RabbitListener(queues = "queue_with_prefetch")
    public void receiveWithACK_B(String msg, Channel channel, Message message) throws InterruptedException, IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("ConsumerB" + "收到消息：{}", msg);

        // 模拟业务处理时间
        Thread.sleep(1);

        channel.basicAck(tag, false);
    }
}
