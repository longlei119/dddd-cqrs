package com.ecommerce.application.service;

/**
 * 未授权访问订单异常
 */
public class UnauthorizedOrderAccessException extends RuntimeException {
    public UnauthorizedOrderAccessException(String message) {
        super(message);
    }
}