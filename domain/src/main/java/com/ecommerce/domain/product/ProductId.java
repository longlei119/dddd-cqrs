package com.ecommerce.domain.product;

import com.ecommerce.domain.ValueObject;
import java.util.Objects;

/**
 * 商品ID值对象
 */
public final class ProductId implements ValueObject {
    private final String value;
    
    private ProductId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("商品ID不能为空");
        }
        this.value = value;
    }
    
    public static ProductId of(String value) {
        return new ProductId(value);
    }
    
    public String value() {
        return value;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ProductId productId = (ProductId) obj;
        return Objects.equals(value, productId.value);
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