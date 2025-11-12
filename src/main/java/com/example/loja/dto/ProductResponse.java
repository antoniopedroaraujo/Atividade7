package com.example.loja.dto;

import java.math.BigDecimal;

public class ProductResponse {
    private String code;
    private String name;
    private BigDecimal originalPrice;
    private BigDecimal discount;
    private BigDecimal finalPrice;
    private String path;

    public ProductResponse() {}

    public ProductResponse(String code, String name, BigDecimal originalPrice, BigDecimal discount, BigDecimal finalPrice, String path) {
        this.code = code;
        this.name = name;
        this.originalPrice = originalPrice;
        this.discount = discount;
        this.finalPrice = finalPrice;
        this.path = path;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public BigDecimal getOriginalPrice() { return originalPrice; }
    public BigDecimal getDiscount() { return discount; }
    public BigDecimal getFinalPrice() { return finalPrice; }
    public String getPath() { return path; }

    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setOriginalPrice(BigDecimal originalPrice) { this.originalPrice = originalPrice; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }
    public void setFinalPrice(BigDecimal finalPrice) { this.finalPrice = finalPrice; }
    public void setPath(String path) { this.path = path; }
}
