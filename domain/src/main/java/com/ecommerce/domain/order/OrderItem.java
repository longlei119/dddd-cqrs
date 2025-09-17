package com.ecommerce.domain.order;

import com.ecommerce.domain.product.ProductId;
import java.util.Objects;

/**
 * 订单项实体
 */
public final class OrderItem {
    private final OrderItemId id;
    private final ProductId productId;
    private final String productName;
    private final int quantity;
    private final Money unitPrice;
    
    private OrderItem(OrderItemId id, ProductId productId, String productName, int quantity, Money unitPrice) {
        this.id = Objects.requireNonNull(id, "订单项ID不能为null");
        this.productId = Objects.requireNonNull(productId, "商品ID不能为null");
        this.productName = Objects.requireNonNull(productName, "商品名称不能为null");
        this.unitPrice = Objects.requireNonNull(unitPrice, "单价不能为null");
        
        if (quantity <= 0) {
            throw new IllegalArgumentException("数量必须大于0");
        }
        this.quantity = quantity;
    }
    
    public static OrderItem create(ProductId productId, String productName, int quantity, Money unitPrice) {
        return new OrderItem(OrderItemId.generate(), productId, productName, quantity, unitPrice);
    }
    
    public static OrderItem restore(OrderItemId id, ProductId productId, String productName, int quantity, Money unitPrice) {
        return new OrderItem(id, productId, productName, quantity, unitPrice);
    }
    
    public Money totalPrice() {
        return unitPrice.multiply(quantity);
    }
    
    public OrderItemId id() {
        return id;
    }
    
    public ProductId productId() {
        return productId;
    }
    
    public String productName() {
        return productName;
    }
    
    public int quantity() {
        return quantity;
    }
    
    public Money unitPrice() {
        return unitPrice;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderItem orderItem = (OrderItem) obj;
        return Objects.equals(id, orderItem.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}