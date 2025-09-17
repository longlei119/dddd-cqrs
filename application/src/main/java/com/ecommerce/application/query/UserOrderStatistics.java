package com.ecommerce.application.query;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * 用户订单统计信息
 */
public final class UserOrderStatistics {
    private final String userId;
    private final long totalOrders;
    private final BigDecimal totalAmount;
    private final BigDecimal averageOrderAmount;
    private final long completedOrders;
    private final long cancelledOrders;
    
    public UserOrderStatistics(String userId, long totalOrders, BigDecimal totalAmount,
                              BigDecimal averageOrderAmount, long completedOrders, long cancelledOrders) {
        this.userId = userId;
        this.totalOrders = totalOrders;
        this.totalAmount = totalAmount;
        this.averageOrderAmount = averageOrderAmount;
        this.completedOrders = completedOrders;
        this.cancelledOrders = cancelledOrders;
    }
    
    public String userId() { return userId; }
    public long totalOrders() { return totalOrders; }
    public BigDecimal totalAmount() { return totalAmount; }
    public BigDecimal averageOrderAmount() { return averageOrderAmount; }
    public long completedOrders() { return completedOrders; }
    public long cancelledOrders() { return cancelledOrders; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UserOrderStatistics that = (UserOrderStatistics) obj;
        return totalOrders == that.totalOrders &&
               completedOrders == that.completedOrders &&
               cancelledOrders == that.cancelledOrders &&
               Objects.equals(userId, that.userId) &&
               Objects.equals(totalAmount, that.totalAmount) &&
               Objects.equals(averageOrderAmount, that.averageOrderAmount);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId, totalOrders, totalAmount, averageOrderAmount, completedOrders, cancelledOrders);
    }
}