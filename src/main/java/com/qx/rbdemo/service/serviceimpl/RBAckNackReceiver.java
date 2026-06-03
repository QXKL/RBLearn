// 容灾教学
package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.amqp.core.Message;
import com.rabbitmq.client.Channel;

import java.io.IOException;


@Data
@Slf4j
@Component
public class RBAckNackReceiver {
    // 这个需要结合rabbitmq一起看
    private int NackCounter = 0;

    // ==============================================
    //     * 1. 消息发送到 errQueue（持久化在 RabbitMQ 中）
    //     * 2. Spring 的 SimpleMessageListenerContainer 拉取消息
    //     * 3. 调用 RBErrReceiver.receive()
    //     * 4. 方法内抛 RuntimeException
    //     * 5. AUTO 模式捕获异常 → 调用 Channel.basicNack(deliveryTag, multiple, requeue=true)
    //     * 6. requeue=true 是默认行为
    //     * 7. RabbitMQ Broker 将该消息重新放回头部（ready 状态）
    //     * 8. 消费者立即再次拉取到同一条消息
    //     * 9. 再次抛异常 → 无限循环
    // ==============================================

    // ==============================================
    // 错误演示
    // ==============================================

    @RabbitListener(queues = "errQueue")
    public void receive(String msg) {
        log.error("消费失败，准备重试...");  // 因为配置变成手动了，所以并不会自动重试，而是像下面那个NoACK一样
        throw new RuntimeException();
    }

    // ==============================================
    // ACK: 消息确认机制
    // RabbitMQ 发送消息时,消息仍然属于RabbitMQ
    // 只有消费者明确说：我处理完了,RabbitMQ 才删除.
    // 即：basicAck()
    //
    // 在spring boot中,rb的ack是默认自动的,即true——没有送到1就一直尝试发送
    // ==============================================

    // ==============================================
    // 切换手动 ACK
    // 请看application.yml配置中的listener.simple.acknowledge
    // ==============================================

    // ==============================================
    // 演示
    //
    // 概念解释：
    // 不使用 Channel：
    // 应用程序 ──TCP连接1──> RabbitMQ
    //         ──TCP连接2──>
    //         ──TCP连接3──> （浪费资源）
    // 使用 Channel：
    // 应用程序 ──TCP连接(含多个Channel)──> RabbitMQ
    //         Channel1（消费者A）
    //         Channel2（消费者B）
    //         Channel3（生产者）
    // 这里的 channel 是 Spring 自动注入的，代表当前消费者使用的通道
    //
    // Delivery Tag（交付标签）：
    // 概念
    // Channel 内的唯一消息标识：每个 Channel 独立维护一个递增的 64 位整数
    // 不是全局唯一：不同 Channel 的 tag 会重复（1,2,3...）
    // 必须配对使用：basicAck(tag, ...) 只能确认同一个 Channel 中对应 tag 的消息
    //
    // basicAck：
    // void basicAck(long deliveryTag, boolean multiple) throws IOException;
    // deliveryTag	要确认的消息标签	12345
    // multiple	是否批量确认	false: 只确认 tag=12345 的消息; true: 确认 ≤12345 的所有未确认消息
    //
    // basicNack（否定确认）:
    // void basicNack(long deliveryTag, boolean multiple, boolean requeue) throws IOException;
    // 告诉 RabbitMQ："这条消息处理失败，请按照策略处理"
    // deliveryTag	要拒绝的消息标签	-
    // multiple	是否批量拒绝	true: 拒绝 ≤tag 的所有消息
    // requeue	是否重新入队	true: 放回队列尾部（可能再次投递）; false: 进入死信队列/丢弃
    // ==============================================
    @RabbitListener(queues = "ack_queue")
    public void receiveWithACK(String msg, Channel channel, Message message) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("[ACK实验] 收到消息: {}", msg);

        // .basicAck 手动确认消息
        channel.basicAck(tag, false);
    }

    @RabbitListener(queues = "no_ack_queue")
    public void receiveWithNoACK(String msg, Channel channel, Message message) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        log.info("[NoACK实验] 收到消息: {}", msg);

        // 消息会一直显示在处理，但是因为没有返回的ACK，所以一直暗暗地占着队列，不会被移除。
    }


    @RabbitListener(queues = "nack_queue")
    public void receiveWithNack(String msg, Channel channel, Message message) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        try {
            log.info("[Nack实验] 收到消息: {}", msg);

            int i = 1/0;

            channel.basicAck(tag, false);
        } catch (Exception e) {
            log.error("消费消息失败");

            // 这里的第三个参数： true -> 重新入队; false -> 不重新入队，消息被丢弃；如果配置了死信队列，会进入 DLX
            channel.basicNack(tag, false, false);   // 在本个示例里面，设置为true肯定是一直重复循环的
        }
    }

    @RabbitListener(queues = "nack_count_queue")
    public void receiveWithNackAndCount(String msg, Channel channel, Message message) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();

        NackCounter++;
        try {
            log.info("[NackAndCount实验] 收到消息: {}", msg);

            int j;

            if (NackCounter%3 == 0) {
                j = 2;
            } else j = 0;

            int i = 1 / j;

            channel.basicAck(tag, false);
        } catch (Exception e) {
            log.error("消费消息失败");

            channel.basicNack(tag, false, true);
        }
    }
}
