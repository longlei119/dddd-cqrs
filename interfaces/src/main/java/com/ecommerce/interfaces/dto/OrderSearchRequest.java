package com.ecommerce.interfaces.dto;

import javax.validation.constraints.Min;
import java.time.LocalDate;
import java.util.Objects;

/**
 * 订单搜索请求DTO
 */
public final class OrderSearchRequest {
    private final String userId;
    private final String status;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String keyword;
    
    @Min(value = 0, message = "页码不能小于0")
    private final int page;
    
    @Min(value = 1, message = "每页大小不能小于1")
    private final int size;
    
    public OrderSearchRequest(String userId, String status, LocalDate startDate, LocalDate endDate, 
                             String keyword, int page, int size) {
        this.userId = userId;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.keyword = keyword;
        this.page = page < 0 ? 0 : page;
        this.size = size <= 0 ? 20 : (size > 100 ? 100 : size); // 限制最大页面大小
    }
    
    public String userId() { return userId; }
    public String status() { return status; }
    public LocalDate startDate() { return startDate; }
    public LocalDate endDate() { return endDate; }
    public String keyword() { return keyword; }
    public int page() { return page; }
    public int size() { return size; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderSearchRequest that = (OrderSearchRequest) obj;
        return page == that.page &&
               size == that.size &&
               Objects.equals(userId, that.userId) &&
               Objects.equals(status, that.status) &&
               Objects.equals(startDate, that.startDate) &&
               Objects.equals(endDate, that.endDate) &&
               Objects.equals(keyword, that.keyword);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId, status, startDate, endDate, keyword, page, size);
    }
}