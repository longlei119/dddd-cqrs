package com.ecommerce.application.query;

import java.util.List;
import java.util.Objects;

/**
 * 订单分页结果
 */
public final class OrderPageResult {
    private final List<OrderDto> orders;
    private final long totalCount;
    private final int currentPage;
    private final int pageSize;
    private final int totalPages;
    
    public OrderPageResult(List<OrderDto> orders, long totalCount, int currentPage, int pageSize, int totalPages) {
        this.orders = orders;
        this.totalCount = totalCount;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
    }
    
    public static OrderPageResult of(List<OrderDto> orders, long totalCount, int currentPage, int pageSize) {
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);
        return new OrderPageResult(orders, totalCount, currentPage, pageSize, totalPages);
    }
    
    public List<OrderDto> orders() { return orders; }
    public long totalCount() { return totalCount; }
    public int currentPage() { return currentPage; }
    public int pageSize() { return pageSize; }
    public int totalPages() { return totalPages; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderPageResult that = (OrderPageResult) obj;
        return totalCount == that.totalCount &&
               currentPage == that.currentPage &&
               pageSize == that.pageSize &&
               totalPages == that.totalPages &&
               Objects.equals(orders, that.orders);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(orders, totalCount, currentPage, pageSize, totalPages);
    }
}