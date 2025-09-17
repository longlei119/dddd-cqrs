package com.ecommerce.application.command;

import java.util.Objects;

/**
 * 支付订单命令
 */
public final class PayOrderCommand {
    private final String orderId;
    private final String userId;
    
    public PayOrderCommand(String orderId, String userId) {
        this.orderId = Objects.requireNonNull(orderId, "订单ID不能为null");
        this.userId = Objects.requireNonNull(userId, "用户ID不能为null");
    }
    
    public String orderId() {
        return orderId;
    }
    
    public String userId() {
        return userId;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PayOrderCommand that = (PayOrderCommand) obj;
        return Objects.equals(orderId, that.orderId) && Objects.equals(userId, that.userId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(orderId, userId);
    }
    
    @Override
    public String toString() {
        return "PayOrderCommand{" +
                "orderId='" + orderId + '\'' +
                ", userId='" + userId + '\'' +
                '}';
    }
}