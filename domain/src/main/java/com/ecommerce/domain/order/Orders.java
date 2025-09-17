package com.ecommerce.domain.order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 订单集合 - 领域集合对象，封装业务逻辑
 */
public final class Orders implements Iterable<Order> {
    private final List<Order> orders;
    
    private Orders(List<Order> orders) {
        this.orders = new ArrayList<>(orders);
    }
    
    public static Orders of(List<Order> orders) {
        return new Orders(orders != null ? orders : Collections.emptyList());
    }
    
    public static Orders empty() {
        return new Orders(Collections.emptyList());
    }
    
    public int size() {
        return orders.size();
    }
    
    public boolean isEmpty() {
        return orders.isEmpty();
    }
    
    public Money totalAmount() {
        return orders.stream()
                    .map(Order::calculateTotalAmount)
                    .reduce(Money.zero(), Money::add);
    }
    
    public Orders filterByStatus(OrderStatus status) {
        List<Order> filtered = orders.stream()
                                   .filter(order -> order.status() == status)
                                   .collect(Collectors.toList());
        return new Orders(filtered);
    }
    
    public Stream<Order> stream() {
        return orders.stream();
    }
    
    public List<Order> toList() {
        return Collections.unmodifiableList(orders);
    }
    
    @Override
    public Iterator<Order> iterator() {
        return Collections.unmodifiableList(orders).iterator();
    }
}