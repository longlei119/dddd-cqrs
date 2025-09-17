package com.ecommerce.application.service;

import com.ecommerce.domain.DomainEvent;

/**
 * 领域事件发布器接口
 */
public interface DomainEventPublisher {
    void publish(DomainEvent event);
}