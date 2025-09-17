package com.ecommerce.application.service;

/**
 * 订单未找到异常
 */
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}