package com.ecommerce.domain;

import java.time.Instant;

/**
 * 领域事件基类
 */
public abstract class DomainEvent {
    private final Instant occurredOn;
    
    protected DomainEvent() {
        this.occurredOn = Instant.now();
    }
    
    public Instant occurredOn() {
        return occurredOn;
    }
}