package com.ecommerce.application.service;

import com.ecommerce.application.command.CreateOrderCommand;
import com.ecommerce.application.command.PayOrderCommand;
import com.ecommerce.domain.order.*;
import com.ecommerce.domain.product.ProductId;
import com.ecommerce.domain.user.UserId;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 订单应用服务 - 编排领域对象，处理用例
 */
public class OrderApplicationService {
    private final OrderRepository orderRepository;
    private final DomainEventPublisher eventPublisher;
    
    public OrderApplicationService(OrderRepository orderRepository, DomainEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }
    
    /**
     * 创建订单用例
     */
    public String createOrder(CreateOrderCommand command) {
        // 1. 转换命令为领域对象
        UserId userId = UserId.of(command.userId());
        
        List<OrderItem> items = command.items().stream()
            .map(item -> OrderItem.create(
                ProductId.of(item.productId()),
                item.productName(),
                item.quantity(),
                Money.of(item.unitPrice())
            ))
            .collect(Collectors.toList());
        
        ShippingAddress shippingAddress = new ShippingAddress(
            command.shippingAddress().receiverName(),
            command.shippingAddress().receiverPhone(),
            command.shippingAddress().province(),
            command.shippingAddress().city(),
            command.shippingAddress().district(),
            command.shippingAddress().detailAddress(),
            command.shippingAddress().postalCode()
        );
        
        // 2. 创建订单聚合
        Order order = Order.create(userId, items, shippingAddress);
        
        // 3. 保存订单
        orderRepository.save(order);
        
        // 4. 发布领域事件
        publishEvents(order);
        
        return order.id().value();
    }
    
    /**
     * 支付订单用例
     */
    public void payOrder(PayOrderCommand command) {
        // 1. 查找订单
        OrderId orderId = OrderId.of(command.orderId());
        Order order = orderRepository.findById(orderId);
        
        if (order == null) {
            throw new OrderNotFoundException("订单不存在: " + command.orderId());
        }
        
        // 2. 验证用户权限
        if (!order.userId().equals(UserId.of(command.userId()))) {
            throw new UnauthorizedOrderAccessException("无权限操作此订单");
        }
        
        // 3. 执行支付
        order.pay();
        
        // 4. 保存订单
        orderRepository.save(order);
        
        // 5. 发布领域事件
        publishEvents(order);
    }
    
    /**
     * 发货
     */
    public void shipOrder(String orderId) {
        OrderId id = OrderId.of(orderId);
        Order order = orderRepository.findById(id);
        
        if (order == null) {
            throw new OrderNotFoundException("订单不存在: " + orderId);
        }
        
        order.ship();
        orderRepository.save(order);
        publishEvents(order);
    }
    
    /**
     * 完成订单
     */
    public void completeOrder(String orderId) {
        OrderId id = OrderId.of(orderId);
        Order order = orderRepository.findById(id);
        
        if (order == null) {
            throw new OrderNotFoundException("订单不存在: " + orderId);
        }
        
        order.complete();
        orderRepository.save(order);
        publishEvents(order);
    }
    
    /**
     * 取消订单
     */
    public void cancelOrder(String orderId, String userId) {
        OrderId id = OrderId.of(orderId);
        Order order = orderRepository.findById(id);
        
        if (order == null) {
            throw new OrderNotFoundException("订单不存在: " + orderId);
        }
        
        if (!order.userId().equals(UserId.of(userId))) {
            throw new UnauthorizedOrderAccessException("无权限操作此订单");
        }
        
        order.cancel();
        orderRepository.save(order);
        publishEvents(order);
    }
    
    private void publishEvents(Order order) {
        order.domainEvents().forEach(eventPublisher::publish);
        order.clearEvents();
    }
}