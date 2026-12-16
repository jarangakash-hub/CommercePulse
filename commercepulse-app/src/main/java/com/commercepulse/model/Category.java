
package com.commercepulse.model;

public class Category {

    private int categoryId;
    private String categoryName;

    // Constructor
    public Category(int categoryId, String categoryName) {

        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    // Getters
    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }
}
