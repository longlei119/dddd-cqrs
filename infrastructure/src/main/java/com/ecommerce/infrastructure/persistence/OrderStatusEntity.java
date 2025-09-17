package com.ecommerce.infrastructure.persistence;

/**
 * 订单状态持久化枚举
 */
public enum OrderStatusEntity {
    PENDING,
    PAID,
    SHIPPED,
    COMPLETED,
    CANCELLED
}