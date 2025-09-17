package com.ecommerce.infrastructure.messaging;

import com.ecommerce.domain.order.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * 订单领域事件处理器
 */
@Component
public class OrderEventHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderEventHandler.class);
    
    @EventListener
    public void handleOrderCreated(OrderCreated event) {
        logger.info("订单创建事件: 订单ID={}, 用户ID={}, 金额={}", 
                   event.orderId().value(), 
                   event.userId().value(), 
                   event.totalAmount().amount());
        
        // 这里可以发送通知、更新库存等
        // 例如：发送邮件通知、减少商品库存、记录审计日志等
    }
    
    @EventListener
    public void handleOrderPaid(OrderPaid event) {
        logger.info("订单支付事件: 订单ID={}, 用户ID={}, 金额={}", 
                   event.orderId().value(), 
                   event.userId().value(), 
                   event.amount().amount());
        
        // 这里可以触发发货流程、发送支付成功通知等
    }
    
    @EventListener
    public void handleOrderShipped(OrderShipped event) {
        logger.info("订单发货事件: 订单ID={}, 用户ID={}", 
                   event.orderId().value(), 
                   event.userId().value());
        
        // 这里可以发送发货通知、更新物流信息等
    }
    
    @EventListener
    public void handleOrderCompleted(OrderCompleted event) {
        logger.info("订单完成事件: 订单ID={}, 用户ID={}", 
                   event.orderId().value(), 
                   event.userId().value());
        
        // 这里可以发送完成通知、触发评价流程等
    }
    
    @EventListener
    public void handleOrderCancelled(OrderCancelled event) {
        logger.info("订单取消事件: 订单ID={}, 用户ID={}", 
                   event.orderId().value(), 
                   event.userId().value());
        
        // 这里可以恢复库存、发送取消通知、处理退款等
    }
}