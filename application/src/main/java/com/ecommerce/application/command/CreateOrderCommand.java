package com.ecommerce.application.command;

import java.util.List;

/**
 * 创建订单命令
 */
public class CreateOrderCommand {
    private final String userId;
    private final List<OrderItemCommand> items;
    private final ShippingAddressCommand shippingAddress;
    
    public CreateOrderCommand(String userId, List<OrderItemCommand> items, ShippingAddressCommand shippingAddress) {
        this.userId = userId;
        this.items = items;
        this.shippingAddress = shippingAddress;
    }
    
    public String userId() { return userId; }
    public List<OrderItemCommand> items() { return items; }
    public ShippingAddressCommand shippingAddress() { return shippingAddress; }
    
    public static class OrderItemCommand {
        private final String productId;
        private final String productName;
        private final int quantity;
        private final double unitPrice;
        
        public OrderItemCommand(String productId, String productName, int quantity, double unitPrice) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }
        
        public String productId() { return productId; }
        public String productName() { return productName; }
        public int quantity() { return quantity; }
        public double unitPrice() { return unitPrice; }
    }
    
    public static class ShippingAddressCommand {
        private final String receiverName;
        private final String receiverPhone;
        private final String province;
        private final String city;
        private final String district;
        private final String detailAddress;
        private final String postalCode;
        
        public ShippingAddressCommand(String receiverName, String receiverPhone, String province, 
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
    }
}