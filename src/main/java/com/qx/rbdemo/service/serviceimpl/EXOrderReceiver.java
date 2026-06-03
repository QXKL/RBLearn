package com.qx.rbdemo.service.serviceimpl;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Data
@Slf4j
@Component
public class EXOrderReceiver {
    // 死信消费者
    @RabbitListener(queues = "ex_dead_order_queue")
    public void order_declared(long id) {
        log.warn("订单超时，进入死信队列");
        log.warn("超时订单id: {}", id);
    }

    // 正常消费者
//    @RabbitListener(queues = "ex_order_ttl_queue")
//    public void order_normal(long id) {
//        log.info("订单正常消费，订单id: {}", id);
//    }
}
