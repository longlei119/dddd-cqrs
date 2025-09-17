package com.ecommerce.interfaces.dto;

import javax.validation.Valid;
import javax.validation.constraints.*;
import java.util.List;
import java.util.Objects;

/**
 * 创建订单请求DTO
 */
public final class CreateOrderRequest {
    
    @NotBlank(message = "用户ID不能为空")
    private final String userId;
    
    @NotEmpty(message = "订单项不能为空")
    @Valid
    private final List<OrderItemRequest> items;
    
    @NotNull(message = "收货地址不能为空")
    @Valid
    private final ShippingAddressRequest shippingAddress;
    
    public CreateOrderRequest(String userId, List<OrderItemRequest> items, ShippingAddressRequest shippingAddress) {
        this.userId = userId;
        this.items = items;
        this.shippingAddress = shippingAddress;
    }
    
    public String userId() { return userId; }
    public List<OrderItemRequest> items() { return items; }
    public ShippingAddressRequest shippingAddress() { return shippingAddress; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CreateOrderRequest that = (CreateOrderRequest) obj;
        return Objects.equals(userId, that.userId) &&
               Objects.equals(items, that.items) &&
               Objects.equals(shippingAddress, that.shippingAddress);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId, items, shippingAddress);
    }
    
    public static final class OrderItemRequest {
        @NotBlank(message = "商品ID不能为空")
        private final String productId;
        
        @NotBlank(message = "商品名称不能为空")
        private final String productName;
        
        @Min(value = 1, message = "数量必须大于0")
        private final int quantity;
        
        @DecimalMin(value = "0.01", message = "单价必须大于0")
        private final double unitPrice;
        
        public OrderItemRequest(String productId, String productName, int quantity, double unitPrice) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }
        
        public String productId() { return productId; }
        public String productName() { return productName; }
        public int quantity() { return quantity; }
        public double unitPrice() { return unitPrice; }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            OrderItemRequest that = (OrderItemRequest) obj;
            return quantity == that.quantity &&
                   Double.compare(that.unitPrice, unitPrice) == 0 &&
                   Objects.equals(productId, that.productId) &&
                   Objects.equals(productName, that.productName);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(productId, productName, quantity, unitPrice);
        }
    }
    
    public static final class ShippingAddressRequest {
        @NotBlank(message = "收货人姓名不能为空")
        private final String receiverName;
        
        @NotBlank(message = "收货人电话不能为空")
        @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
        private final String receiverPhone;
        
        @NotBlank(message = "省份不能为空")
        private final String province;
        
        @NotBlank(message = "城市不能为空")
        private final String city;
        
        @NotBlank(message = "区县不能为空")
        private final String district;
        
        @NotBlank(message = "详细地址不能为空")
        private final String detailAddress;
        
        private final String postalCode;
        
        public ShippingAddressRequest(String receiverName, String receiverPhone, String province,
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
            ShippingAddressRequest that = (ShippingAddressRequest) obj;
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