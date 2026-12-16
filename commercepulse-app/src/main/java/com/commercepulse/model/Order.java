
package com.commercepulse.model;

import java.time.LocalDate;

public class Order {

    private int orderId;
    private int customerId;
    private LocalDate orderDate;
    private String orderStatus;

    public Order(int orderId, int customerId, LocalDate orderDate, String orderStatus) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
}
