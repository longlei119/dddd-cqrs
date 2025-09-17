package com.ecommerce.application.query;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * 订单查询DTO
 */
public final class OrderDto {
    private final String id;
    private final String userId;
    private final List<OrderItemDto> items;
    private final BigDecimal totalAmount;
    private final String status;
    private final ShippingAddressDto shippingAddress;
    private final Instant createdAt;
    private final Instant updatedAt;
    
    public OrderDto(String id, String userId, List<OrderItemDto> items, BigDecimal totalAmount, 
                   String status, ShippingAddressDto shippingAddress, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = status;
        this.shippingAddress = shippingAddress;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    public String id() { return id; }
    public String userId() { return userId; }
    public List<OrderItemDto> items() { return items; }
    public BigDecimal totalAmount() { return totalAmount; }
    public String status() { return status; }
    public ShippingAddressDto shippingAddress() { return shippingAddress; }
    public Instant createdAt() { return createdAt; }
    public Instant updatedAt() { return updatedAt; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderDto orderDto = (OrderDto) obj;
        return Objects.equals(id, orderDto.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    public static final class OrderItemDto {
        private final String id;
        private final String productId;
        private final String productName;
        private final int quantity;
        private final BigDecimal unitPrice;
        private final BigDecimal totalPrice;
        
        public OrderItemDto(String id, String productId, String productName, int quantity, 
                           BigDecimal unitPrice, BigDecimal totalPrice) {
            this.id = id;
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.totalPrice = totalPrice;
        }
        
        public String id() { return id; }
        public String productId() { return productId; }
        public String productName() { return productName; }
        public int quantity() { return quantity; }
        public BigDecimal unitPrice() { return unitPrice; }
        public BigDecimal totalPrice() { return totalPrice; }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            OrderItemDto that = (OrderItemDto) obj;
            return Objects.equals(id, that.id);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }
    
    public static final class ShippingAddressDto {
        private final String receiverName;
        private final String receiverPhone;
        private final String province;
        private final String city;
        private final String district;
        private final String detailAddress;
        private final String postalCode;
        
        public ShippingAddressDto(String receiverName, String receiverPhone, String province, 
                                 String city, String district, String detailAddress, String postalCode) {
            this.receiverName = receiverName;
            this.receiverPhone = receiverPhone;
            this.province = province;
            this.city = city;
            this.district = district;
            this.detailAddress = detailAddress;
            this.postalCode = postalCode;
        }
        
        public String receiverName() { return receiverName; }
        public String receiverPhone() { return receiverPhone; }
        public String province() { return province; }
        public String city() { return city; }
        public String district() { return district; }
        public String detailAddress() { return detailAddress; }
        public String postalCode() { return postalCode; }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            ShippingAddressDto that = (ShippingAddressDto) obj;
            return Objects.equals(receiverName, that.receiverName) &&
                   Objects.equals(receiverPhone, that.receiverPhone) &&
                   Objects.equals(province, that.province) &&
                   Objects.equals(city, that.city) &&
                   Objects.equals(district, that.district) &&
                   Objects.equals(detailAddress, that.detailAddress) &&
                   Objects.equals(postalCode, that.postalCode);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(receiverName, receiverPhone, province, city, district, detailAddress, postalCode);
        }
    }
}