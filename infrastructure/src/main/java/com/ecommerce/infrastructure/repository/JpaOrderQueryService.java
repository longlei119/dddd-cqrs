package com.ecommerce.infrastructure.repository;

import com.ecommerce.application.query.*;
import com.ecommerce.infrastructure.persistence.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 基于JPA的订单查询服务实现
 */
@Service
@Transactional(readOnly = true)
public class JpaOrderQueryService implements OrderQueryService {
    
    private final OrderJpaRepository jpaRepository;
    
    public JpaOrderQueryService(OrderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public OrderPageResult findOrdersByUserId(String userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<OrderEntity> entityPage = jpaRepository.findByUserId(userId, pageable);
        
        List<OrderDto> orders = entityPage.getContent().stream()
                                        .map(this::toDto)
                                        .collect(Collectors.toList());
        
        return OrderPageResult.of(orders, entityPage.getTotalElements(), page, size);
    }
    
    @Override
    public OrderPageResult searchOrders(OrderSearchCriteria criteria) {
        Pageable pageable = PageRequest.of(criteria.page(), criteria.size(), 
                                         Sort.by("createdAt").descending());
        
        OrderStatusEntity status = criteria.status() != null ? 
            OrderStatusEntity.valueOf(criteria.status()) : null;
        
        Instant startDate = criteria.startDate() != null ? 
            criteria.startDate().atStartOfDay().toInstant(ZoneOffset.UTC) : null;
        
        Instant endDate = criteria.endDate() != null ? 
            criteria.endDate().plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC) : null;
        
        Page<OrderEntity> entityPage = jpaRepository.searchOrders(
            criteria.userId(), status, startDate, endDate, pageable);
        
        List<OrderDto> orders = entityPage.getContent().stream()
                                        .map(this::toDto)
                                        .collect(Collectors.toList());
        
        return OrderPageResult.of(orders, entityPage.getTotalElements(), 
                                criteria.page(), criteria.size());
    }
    
    @Override
    public OrderStatistics getOrderStatistics(String startDate, String endDate) {
        Instant start = startDate != null ? 
            LocalDate.parse(startDate).atStartOfDay().toInstant(ZoneOffset.UTC) : null;
        Instant end = endDate != null ? 
            LocalDate.parse(endDate).plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC) : null;
        
        long totalOrders = jpaRepository.count();
        long pendingOrders = jpaRepository.countByStatus(OrderStatusEntity.PENDING);
        long paidOrders = jpaRepository.countByStatus(OrderStatusEntity.PAID);
        long shippedOrders = jpaRepository.countByStatus(OrderStatusEntity.SHIPPED);
        long completedOrders = jpaRepository.countByStatus(OrderStatusEntity.COMPLETED);
        long cancelledOrders = jpaRepository.countByStatus(OrderStatusEntity.CANCELLED);
        
        BigDecimal totalAmount = jpaRepository.sumTotalAmount(start, end);
        BigDecimal averageOrderAmount = totalOrders > 0 ? 
            totalAmount.divide(BigDecimal.valueOf(totalOrders), 2, BigDecimal.ROUND_HALF_UP) : 
            BigDecimal.ZERO;
        
        return new OrderStatistics(
            totalOrders, pendingOrders, paidOrders, shippedOrders, 
            completedOrders, cancelledOrders, totalAmount, averageOrderAmount
        );
    }
    
    @Override
    public UserOrderStatistics getUserOrderStatistics(String userId) {
        List<OrderEntity> userOrders = jpaRepository.findByUserId(userId);
        
        long totalOrders = userOrders.size();
        BigDecimal totalAmount = userOrders.stream()
            .map(OrderEntity::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal averageOrderAmount = totalOrders > 0 ? 
            totalAmount.divide(BigDecimal.valueOf(totalOrders), 2, BigDecimal.ROUND_HALF_UP) : 
            BigDecimal.ZERO;
        
        long completedOrders = userOrders.stream()
            .mapToLong(order -> order.getStatus() == OrderStatusEntity.COMPLETED ? 1 : 0)
            .sum();
        
        long cancelledOrders = userOrders.stream()
            .mapToLong(order -> order.getStatus() == OrderStatusEntity.CANCELLED ? 1 : 0)
            .sum();
        
        return new UserOrderStatistics(
            userId, totalOrders, totalAmount, averageOrderAmount, 
            completedOrders, cancelledOrders
        );
    }
    
    /**
     * 实体转换为DTO
     */
    private OrderDto toDto(OrderEntity entity) {
        List<OrderDto.OrderItemDto> itemDtos = entity.getItems().stream()
            .map(item -> new OrderDto.OrderItemDto(
                item.getId(),
                item.getProductId(),
                item.getProductName(),
                item.getQuantity(),
                item.getUnitPrice(),
                item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
            ))
            .collect(Collectors.toList());
        
        OrderDto.ShippingAddressDto addressDto = new OrderDto.ShippingAddressDto(
            entity.getReceiverName(),
            entity.getReceiverPhone(),
            entity.getProvince(),
            entity.getCity(),
            entity.getDistrict(),
            entity.getDetailAddress(),
            entity.getPostalCode()
        );
        
        return new OrderDto(
            entity.getId(),
            entity.getUserId(),
            itemDtos,
            entity.getTotalAmount(),
            entity.getStatus().name(),
            addressDto,
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}