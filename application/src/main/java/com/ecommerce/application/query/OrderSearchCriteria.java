package com.ecommerce.application.query;

import java.time.LocalDate;
import java.util.Objects;

/**
 * 订单搜索条件
 */
public final class OrderSearchCriteria {
    private final String userId;
    private final String status;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String keyword;
    private final int page;
    private final int size;
    
    public OrderSearchCriteria(String userId, String status, LocalDate startDate, LocalDate endDate, 
                              String keyword, int page, int size) {
        this.userId = userId;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.keyword = keyword;
        this.page = page;
        this.size = size;
    }
    
    public static Builder builder() {
        return new Builder();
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
        OrderSearchCriteria that = (OrderSearchCriteria) obj;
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
    
    public static class Builder {
        private String userId;
        private String status;
        private LocalDate startDate;
        private LocalDate endDate;
        private String keyword;
        private int page = 0;
        private int size = 20;
        
        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }
        
        public Builder status(String status) {
            this.status = status;
            return this;
        }
        
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }
        
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }
        
        public Builder keyword(String keyword) {
            this.keyword = keyword;
            return this;
        }
        
        public Builder page(int page) {
            this.page = page;
            return this;
        }
        
        public Builder size(int size) {
            this.size = size;
            return this;
        }
        
        public OrderSearchCriteria build() {
            return new OrderSearchCriteria(userId, status, startDate, endDate, keyword, page, size);
        }
    }
}