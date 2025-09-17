package com.ecommerce.domain.order;

import com.ecommerce.domain.DomainEvent;
import com.ecommerce.domain.user.UserId;

/**
 * 订单创建事件
 */
public final class OrderCreated extends DomainEvent {
    private final OrderId orderId;
    private final UserId userId;
    private final Money totalAmount;
    
    public OrderCreated(OrderId orderId, UserId userId, Money totalAmount) {
        super();
        this.orderId = orderId;
        this.userId = userId;
        this.totalAmount = totalAmount;
    }
    
    public OrderId orderId() {
        return orderId;
    }
    
    public UserId userId() {
        return userId;
    }
    
    public Money totalAmount() {
        return totalAmount;
    }
}