package com.ecommerce.interfaces.rest;

import com.ecommerce.application.service.OrderNotFoundException;
import com.ecommerce.application.service.UnauthorizedOrderAccessException;
import com.ecommerce.interfaces.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @ExceptionHandler(OrderNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Void> handleOrderNotFound(OrderNotFoundException ex) {
        logger.warn("订单未找到: {}", ex.getMessage());
        return ApiResponse.error(ex.getMessage(), "ORDER_NOT_FOUND");
    }
    
    @ExceptionHandler(UnauthorizedOrderAccessException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiResponse<Void> handleUnauthorizedAccess(UnauthorizedOrderAccessException ex) {
        logger.warn("未授权访问: {}", ex.getMessage());
        return ApiResponse.error(ex.getMessage(), "UNAUTHORIZED_ACCESS");
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Void> handleIllegalArgument(IllegalArgumentException ex) {
        logger.warn("参数错误: {}", ex.getMessage());
        return ApiResponse.error(ex.getMessage(), "INVALID_ARGUMENT");
    }
    
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Void> handleIllegalState(IllegalStateException ex) {
        logger.warn("状态错误: {}", ex.getMessage());
        return ApiResponse.error(ex.getMessage(), "INVALID_STATE");
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        logger.warn("参数验证失败: {}", errors);
        return new ApiResponse<>(false, "参数验证失败", errors, "VALIDATION_ERROR");
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Void> handleGenericException(Exception ex) {
        logger.error("系统异常", ex);
        return ApiResponse.error("系统内部错误", "INTERNAL_ERROR");
    }
}