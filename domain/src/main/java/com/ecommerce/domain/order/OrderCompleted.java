package com.ecommerce.domain.order;

import com.ecommerce.domain.DomainEvent;
import com.ecommerce.domain.user.UserId;

/**
 * 订单完成事件
 */
public final class OrderCompleted extends DomainEvent {
    private final OrderId orderId;
    private final UserId userId;
    
    public OrderCompleted(OrderId orderId, UserId userId) {
        super();
        this.orderId = orderId;
        this.userId = userId;
    }
    
    public OrderId orderId() {
        return orderId;
    }
    
    public UserId userId() {
        return userId;
    }
}