package com.ecommerce.application.query;

import java.util.List;

/**
 * 订单查询服务接口 - 处理复杂查询和统计
 */
public interface OrderQueryService {
    
    /**
     * 根据用户ID分页查询订单
     */
    OrderPageResult findOrdersByUserId(String userId, int page, int size);
    
    /**
     * 根据条件搜索订单
     */
    OrderPageResult searchOrders(OrderSearchCriteria criteria);
    
    /**
     * 获取订单统计信息
     */
    OrderStatistics getOrderStatistics(String startDate, String endDate);
    
    /**
     * 获取用户订单统计
     */
    UserOrderStatistics getUserOrderStatistics(String userId);
}