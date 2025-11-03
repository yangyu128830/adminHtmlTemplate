package com.admin.demo.entity;

public class DiscountProduct {
    private Long id;
    private String productName;
    private Double originalPrice;
    private Double discountPrice;
    private Integer applicableLevel;
    private String description;
    
    // 构造方法
    public DiscountProduct() {
    }
    
    public DiscountProduct(String productName, Double originalPrice, Double discountPrice, Integer applicableLevel, String description) {
        this.productName = productName;
        this.originalPrice = originalPrice;
        this.discountPrice = discountPrice;
        this.applicableLevel = applicableLevel;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public Double getOriginalPrice() {
        return originalPrice;
    }
    
    public void setOriginalPrice(Double originalPrice) {
        this.originalPrice = originalPrice;
    }
    
    public Double getDiscountPrice() {
        return discountPrice;
    }
    
    public void setDiscountPrice(Double discountPrice) {
        this.discountPrice = discountPrice;
    }
    
    public Integer getApplicableLevel() {
        return applicableLevel;
    }
    
    public void setApplicableLevel(Integer applicableLevel) {
        this.applicableLevel = applicableLevel;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}