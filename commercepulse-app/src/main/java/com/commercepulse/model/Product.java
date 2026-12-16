package com.commercepulse.model;
import java.math.BigDecimal;

public class Product {

    private int productId;
    private String productName;
    private Integer categoryId;
    private BigDecimal price;
    private BigDecimal costPrice;

    public Product(int productId, String productName,
                   Integer categoryId, BigDecimal price,
                   BigDecimal costPrice) {

        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.price = price;
        this.costPrice = costPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }
}
