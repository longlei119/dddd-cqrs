package com.ecommerce.domain.order;

import com.ecommerce.domain.DomainEvent;
import com.ecommerce.domain.user.UserId;

/**
 * 订单发货事件
 */
public final class OrderShipped extends DomainEvent {
    private final OrderId orderId;
    private final UserId userId;
    
    public OrderShipped(OrderId orderId, UserId userId) {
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