package com.ecommerce.domain.order;

import com.ecommerce.domain.DomainEvent;
import com.ecommerce.domain.user.UserId;

/**
 * 订单支付事件
 */
public final class OrderPaid extends DomainEvent {
    private final OrderId orderId;
    private final UserId userId;
    private final Money amount;
    
    public OrderPaid(OrderId orderId, UserId userId, Money amount) {
        super();
        this.orderId = orderId;
        this.userId = userId;
        this.amount = amount;
    }
    
    public OrderId orderId() {
        return orderId;
    }
    
    public UserId userId() {
        return userId;
    }
    
    public Money amount() {
        return amount;
    }
}