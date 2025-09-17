package com.ecommerce.bootstrap.config;

import com.ecommerce.application.service.DomainEventPublisher;
import com.ecommerce.application.service.OrderApplicationService;
import com.ecommerce.domain.order.OrderRepository;
import com.ecommerce.infrastructure.messaging.SpringDomainEventPublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 应用配置类 - 注册应用服务Bean
 */
@Configuration
public class ApplicationConfig {
    
    /**
     * 领域事件发布器
     */
    @Bean
    public DomainEventPublisher domainEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        return new SpringDomainEventPublisher(applicationEventPublisher);
    }
    
    /**
     * 订单应用服务
     */
    @Bean
    public OrderApplicationService orderApplicationService(
            OrderRepository orderRepository,
            DomainEventPublisher domainEventPublisher) {
        return new OrderApplicationService(orderRepository, domainEventPublisher);
    }
}