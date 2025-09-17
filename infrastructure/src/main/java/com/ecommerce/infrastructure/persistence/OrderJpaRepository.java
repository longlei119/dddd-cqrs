package com.ecommerce.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

/**
 * 订单JPA仓储接口
 */
@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, String> {
    
    /**
     * 根据用户ID查找订单
     */
    List<OrderEntity> findByUserId(String userId);
    
    /**
     * 根据用户ID分页查找订单
     */
    Page<OrderEntity> findByUserId(String userId, Pageable pageable);
    
    /**
     * 根据状态查找订单
     */
    List<OrderEntity> findByStatus(OrderStatusEntity status);
    
    /**
     * 根据用户ID和状态查找订单
     */
    List<OrderEntity> findByUserIdAndStatus(String userId, OrderStatusEntity status);
    
    /**
     * 根据创建时间范围查找订单
     */
    List<OrderEntity> findByCreatedAtBetween(Instant startTime, Instant endTime);
    
    /**
     * 复杂查询 - 根据多个条件搜索订单
     */
    @Query("SELECT o FROM OrderEntity o WHERE " +
           "(:userId IS NULL OR o.userId = :userId) AND " +
           "(:status IS NULL OR o.status = :status) AND " +
           "(:startDate IS NULL OR o.createdAt >= :startDate) AND " +
           "(:endDate IS NULL OR o.createdAt <= :endDate)")
    Page<OrderEntity> searchOrders(@Param("userId") String userId,
                                  @Param("status") OrderStatusEntity status,
                                  @Param("startDate") Instant startDate,
                                  @Param("endDate") Instant endDate,
                                  Pageable pageable);
    
    /**
     * 统计订单数量
     */
    @Query("SELECT COUNT(o) FROM OrderEntity o WHERE o.status = :status")
    long countByStatus(@Param("status") OrderStatusEntity status);
    
    /**
     * 统计总金额
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM OrderEntity o WHERE " +
           "(:startDate IS NULL OR o.createdAt >= :startDate) AND " +
           "(:endDate IS NULL OR o.createdAt <= :endDate)")
    java.math.BigDecimal sumTotalAmount(@Param("startDate") Instant startDate,
                                       @Param("endDate") Instant endDate);
}