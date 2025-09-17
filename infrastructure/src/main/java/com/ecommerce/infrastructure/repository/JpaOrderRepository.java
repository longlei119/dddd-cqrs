package com.ecommerce.infrastructure.repository;

import com.ecommerce.domain.order.*;
import com.ecommerce.domain.product.ProductId;
import com.ecommerce.domain.user.UserId;
import com.ecommerce.infrastructure.persistence.*;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 基于JPA的订单仓储实现
 */
@Component
@Transactional
public class JpaOrderRepository implements OrderRepository {
    
    private final OrderJpaRepository jpaRepository;
    
    public JpaOrderRepository(OrderJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public void save(Order order) {
        OrderEntity entity = toEntity(order);
        jpaRepository.save(entity);
    }
    
    @Override
    public Order findById(OrderId orderId) {
        return jpaRepository.findById(orderId.value())
                           .map(this::toDomain)
                           .orElse(null);
    }
    
    @Override
    public Orders findByUserId(UserId userId) {
        List<OrderEntity> entities = jpaRepository.findByUserId(userId.value());
        List<Order> orders = entities.stream()
                                   .map(this::toDomain)
                                   .collect(Collectors.toList());
        return Orders.of(orders);
    }
    
    @Override
    public Orders findByStatus(OrderStatus status) {
        OrderStatusEntity statusEntity = mapToStatusEntity(status);
        List<OrderEntity> entities = jpaRepository.findByStatus(statusEntity);
        List<Order> orders = entities.stream()
                                   .map(this::toDomain)
                                   .collect(Collectors.toList());
        return Orders.of(orders);
    }
    
    @Override
    public void remove(OrderId orderId) {
        jpaRepository.deleteById(orderId.value());
    }
    
    @Override
    public boolean exists(OrderId orderId) {
        return jpaRepository.existsById(orderId.value());
    }
    
    /**
     * 领域对象转换为持久化实体
     */
    private OrderEntity toEntity(Order order) {
        OrderEntity entity = new OrderEntity();
        entity.setId(order.id().value());
        entity.setUserId(order.userId().value());
        entity.setTotalAmount(order.calculateTotalAmount().amount());
        entity.setStatus(mapToStatusEntity(order.status()));
        
        // 收货地址
        ShippingAddress address = order.shippingAddress();
        entity.setReceiverName(address.receiverName());
        entity.setReceiverPhone(address.receiverPhone());
        entity.setProvince(address.province());
        entity.setCity(address.city());
        entity.setDistrict(address.district());
        entity.setDetailAddress(address.detailAddress());
        entity.setPostalCode(address.postalCode());
        
        entity.setCreatedAt(order.createdAt());
        entity.setUpdatedAt(order.updatedAt());
        
        // 订单项
        List<OrderItemEntity> itemEntities = order.items().stream()
            .map(item -> {
                OrderItemEntity itemEntity = new OrderItemEntity();
                itemEntity.setId(item.id().value());
                itemEntity.setOrder(entity);
                itemEntity.setProductId(item.productId().value());
                itemEntity.setProductName(item.productName());
                itemEntity.setQuantity(item.quantity());
                itemEntity.setUnitPrice(item.unitPrice().amount());
                return itemEntity;
            })
            .collect(Collectors.toList());
        
        entity.setItems(itemEntities);
        
        return entity;
    }
    
    /**
     * 持久化实体转换为领域对象
     */
    private Order toDomain(OrderEntity entity) {
        OrderId orderId = OrderId.of(entity.getId());
        UserId userId = UserId.of(entity.getUserId());
        
        // 收货地址
        ShippingAddress shippingAddress = new ShippingAddress(
            entity.getReceiverName(),
            entity.getReceiverPhone(),
            entity.getProvince(),
            entity.getCity(),
            entity.getDistrict(),
            entity.getDetailAddress(),
            entity.getPostalCode()
        );
        
        // 订单项
        List<OrderItem> items = entity.getItems().stream()
            .map(itemEntity -> OrderItem.restore(
                OrderItemId.of(itemEntity.getId()),
                ProductId.of(itemEntity.getProductId()),
                itemEntity.getProductName(),
                itemEntity.getQuantity(),
                Money.of(itemEntity.getUnitPrice())
            ))
            .collect(Collectors.toList());
        
        return Order.restore(
            orderId,
            userId,
            items,
            mapToDomainStatus(entity.getStatus()),
            shippingAddress,
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
    
    /**
     * 领域状态转换为持久化状态
     */
    private OrderStatusEntity mapToStatusEntity(OrderStatus status) {
        switch (status) {
            case PENDING: return OrderStatusEntity.PENDING;
            case PAID: return OrderStatusEntity.PAID;
            case SHIPPED: return OrderStatusEntity.SHIPPED;
            case COMPLETED: return OrderStatusEntity.COMPLETED;
            case CANCELLED: return OrderStatusEntity.CANCELLED;
            default: throw new IllegalArgumentException("Unknown status: " + status);
        }
    }
    
    /**
     * 持久化状态转换为领域状态
     */
    private OrderStatus mapToDomainStatus(OrderStatusEntity status) {
        switch (status) {
            case PENDING: return OrderStatus.PENDING;
            case PAID: return OrderStatus.PAID;
            case SHIPPED: return OrderStatus.SHIPPED;
            case COMPLETED: return OrderStatus.COMPLETED;
            case CANCELLED: return OrderStatus.CANCELLED;
            default: throw new IllegalArgumentException("Unknown status: " + status);
        }
    }
}