package com.session18_bai5.dto;

public class RevenueResponse {

    private String type;
    private Double totalRevenue;
    private Long totalOrders;

    public RevenueResponse(String type, Double totalRevenue, Long totalOrders) {
        this.type = type;
        this.totalRevenue = totalRevenue;
        this.totalOrders = totalOrders;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }
}
