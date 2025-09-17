package com.ecommerce.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 聚合根基类
 */
public abstract class AggregateRoot<ID> {
    private final List<DomainEvent> domainEvents = new ArrayList<>();
    
    protected void recordEvent(DomainEvent event) {
        domainEvents.add(event);
    }
    
    public List<DomainEvent> domainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }
    
    public void clearEvents() {
        domainEvents.clear();
    }
    
    public abstract ID id();
}