package com.ecommerce.domain.order;

import com.ecommerce.domain.ValueObject;
import java.util.Objects;

/**
 * 收货地址值对象
 */
public final class ShippingAddress implements ValueObject {
    private final String receiverName;
    private final String receiverPhone;
    private final String province;
    private final String city;
    private final String district;
    private final String detailAddress;
    private final String postalCode;
    
    public ShippingAddress(String receiverName, String receiverPhone, String province, 
                          String city, String district, String detailAddress, String postalCode) {
        this.receiverName = requireNonEmpty(receiverName, "收货人姓名不能为空");
        this.receiverPhone = requireNonEmpty(receiverPhone, "收货人电话不能为空");
        this.province = requireNonEmpty(province, "省份不能为空");
        this.city = requireNonEmpty(city, "城市不能为空");
        this.district = requireNonEmpty(district, "区县不能为空");
        this.detailAddress = requireNonEmpty(detailAddress, "详细地址不能为空");
        this.postalCode = postalCode; // 邮编可以为空
    }
    
    private String requireNonEmpty(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }
    
    public String fullAddress() {
        return province + city + district + detailAddress;
    }
    
    public String receiverName() {
        return receiverName;
    }
    
    public String receiverPhone() {
        return receiverPhone;
    }
    
    public String province() {
        return province;
    }
    
    public String city() {
        return city;
    }
    
    public String district() {
        return district;
    }
    
    public String detailAddress() {
        return detailAddress;
    }
    
    public String postalCode() {
        return postalCode;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ShippingAddress that = (ShippingAddress) obj;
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
    
    @Override
    public String toString() {
        return fullAddress() + " " + receiverName + " " + receiverPhone;
    }
}