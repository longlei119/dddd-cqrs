package com.ecommerce.domain.order;

import com.ecommerce.domain.ValueObject;
import java.util.Objects;

/**
 * 订单项ID值对象
 */
public final class OrderItemId implements ValueObject {
    private final String value;
    
    private OrderItemId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("订单项ID不能为空");
        }
        this.value = value;
    }
    
    public static OrderItemId of(String value) {
        return new OrderItemId(value);
    }
    
    public static OrderItemId generate() {
        return new OrderItemId(java.util.UUID.randomUUID().toString());
    }
    
    public String value() {
        return value;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderItemId that = (OrderItemId) obj;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}