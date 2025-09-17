package com.ecommerce.domain.order;

import com.ecommerce.domain.user.UserId;

/**
 * 订单仓储接口 - 纯领域接口，不依赖任何技术框架
 */
public interface OrderRepository {
    
    /**
     * 保存订单
     */
    void save(Order order);
    
    /**
     * 根据ID查找订单
     */
    Order findById(OrderId orderId);
    
    /**
     * 根据用户ID查找订单
     */
    Orders findByUserId(UserId userId);
    
    /**
     * 根据状态查找订单
     */
    Orders findByStatus(OrderStatus status);
    
    /**
     * 删除订单
     */
    void remove(OrderId orderId);
    
    /**
     * 检查订单是否存在
     */
    boolean exists(OrderId orderId);
}