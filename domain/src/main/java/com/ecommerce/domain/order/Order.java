package com.ecommerce.domain.order;

import com.ecommerce.domain.AggregateRoot;
import com.ecommerce.domain.user.UserId;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 订单聚合根
 */
public final class Order extends AggregateRoot<OrderId> {
    private final OrderId id;
    private final UserId userId;
    private final List<OrderItem> items;
    private OrderStatus status;
    private final ShippingAddress shippingAddress;
    private final Instant createdAt;
    private Instant updatedAt;
    
    private Order(OrderId id, UserId userId, List<OrderItem> items, 
                 ShippingAddress shippingAddress, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "订单ID不能为null");
        this.userId = Objects.requireNonNull(userId, "用户ID不能为null");
        this.shippingAddress = Objects.requireNonNull(shippingAddress, "收货地址不能为null");
        this.createdAt = Objects.requireNonNull(createdAt, "创建时间不能为null");
        
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("订单项不能为空");
        }
        this.items = new ArrayList<>(items);
        this.status = OrderStatus.PENDING;
        this.updatedAt = createdAt;
        
        // 记录领域事件
        recordEvent(new OrderCreated(id, userId, calculateTotalAmount()));
    }
    
    public static Order create(UserId userId, List<OrderItem> items, ShippingAddress shippingAddress) {
        return new Order(OrderId.generate(), userId, items, shippingAddress, Instant.now());
    }
    
    public static Order restore(OrderId id, UserId userId, List<OrderItem> items, 
                               OrderStatus status, ShippingAddress shippingAddress,
                               Instant createdAt, Instant updatedAt) {
        Order order = new Order(id, userId, items, shippingAddress, createdAt);
        order.status = status;
        order.updatedAt = updatedAt;
        order.clearEvents(); // 恢复的订单不需要事件
        return order;
    }
    
    public void pay() {
        if (!status.canTransitionTo(OrderStatus.PAID)) {
            throw new IllegalStateException("订单状态不允许支付操作");
        }
        this.status = OrderStatus.PAID;
        this.updatedAt = Instant.now();
        recordEvent(new OrderPaid(id, userId, calculateTotalAmount()));
    }
    
    public void ship() {
        if (!status.canTransitionTo(OrderStatus.SHIPPED)) {
            throw new IllegalStateException("订单状态不允许发货操作");
        }
        this.status = OrderStatus.SHIPPED;
        this.updatedAt = Instant.now();
        recordEvent(new OrderShipped(id, userId));
    }
    
    public void complete() {
        if (!status.canTransitionTo(OrderStatus.COMPLETED)) {
            throw new IllegalStateException("订单状态不允许完成操作");
        }
        this.status = OrderStatus.COMPLETED;
        this.updatedAt = Instant.now();
        recordEvent(new OrderCompleted(id, userId));
    }
    
    public void cancel() {
        if (!status.canTransitionTo(OrderStatus.CANCELLED)) {
            throw new IllegalStateException("订单状态不允许取消操作");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = Instant.now();
        recordEvent(new OrderCancelled(id, userId));
    }
    
    public Money calculateTotalAmount() {
        return items.stream()
                   .map(OrderItem::totalPrice)
                   .reduce(Money.zero(), Money::add);
    }
    
    @Override
    public OrderId id() {
        return id;
    }
    
    public UserId userId() {
        return userId;
    }
    
    public List<OrderItem> items() {
        return Collections.unmodifiableList(items);
    }
    
    public OrderStatus status() {
        return status;
    }
    
    public ShippingAddress shippingAddress() {
        return shippingAddress;
    }
    
    public Instant createdAt() {
        return createdAt;
    }
    
    public Instant updatedAt() {
        return updatedAt;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        return Objects.equals(id, order.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}