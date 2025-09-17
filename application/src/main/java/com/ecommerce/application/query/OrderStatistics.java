package com.ecommerce.application.query;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * 订单统计信息
 */
public final class OrderStatistics {
    private final long totalOrders;
    private final long pendingOrders;
    private final long paidOrders;
    private final long shippedOrders;
    private final long completedOrders;
    private final long cancelledOrders;
    private final BigDecimal totalAmount;
    private final BigDecimal averageOrderAmount;
    
    public OrderStatistics(long totalOrders, long pendingOrders, long paidOrders, long shippedOrders,
                          long completedOrders, long cancelledOrders, BigDecimal totalAmount, BigDecimal averageOrderAmount) {
        this.totalOrders = totalOrders;
        this.pendingOrders = pendingOrders;
        this.paidOrders = paidOrders;
        this.shippedOrders = shippedOrders;
        this.completedOrders = completedOrders;
        this.cancelledOrders = cancelledOrders;
        this.totalAmount = totalAmount;
        this.averageOrderAmount = averageOrderAmount;
    }
    
    public long totalOrders() { return totalOrders; }
    public long pendingOrders() { return pendingOrders; }
    public long paidOrders() { return paidOrders; }
    public long shippedOrders() { return shippedOrders; }
    public long completedOrders() { return completedOrders; }
    public long cancelledOrders() { return cancelledOrders; }
    public BigDecimal totalAmount() { return totalAmount; }
    public BigDecimal averageOrderAmount() { return averageOrderAmount; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderStatistics that = (OrderStatistics) obj;
        return totalOrders == that.totalOrders &&
               pendingOrders == that.pendingOrders &&
               paidOrders == that.paidOrders &&
               shippedOrders == that.shippedOrders &&
               completedOrders == that.completedOrders &&
               cancelledOrders == that.cancelledOrders &&
               Objects.equals(totalAmount, that.totalAmount) &&
               Objects.equals(averageOrderAmount, that.averageOrderAmount);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(totalOrders, pendingOrders, paidOrders, shippedOrders, 
                           completedOrders, cancelledOrders, totalAmount, averageOrderAmount);
    }
}