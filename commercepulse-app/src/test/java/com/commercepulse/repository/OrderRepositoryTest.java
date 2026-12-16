
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Order;

import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;

public class OrderRepositoryTest {

    // Get an existing customer ID for the foreign key
    private int getExistingCustomerId() throws SQLException {

        String sql = "SELECT customer_id FROM customers LIMIT 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt("customer_id");
            }
        }

        throw new IllegalStateException("No customers found in database.");
    }

    // Create a test order
    private Order createTestOrder() throws SQLException {

        OrderRepository repository = new OrderRepository();

        Order order = new Order(
            0,
            getExistingCustomerId(),
            LocalDate.now(),
            "Pending"
        );

        boolean added = repository.addOrder(order);
        assertTrue(added);

        // Find the newly created order
        List<Order> orders = repository.getAllOrders();

        return orders.stream()
                .filter(o -> o.getCustomerId() == order.getCustomerId())
                .filter(o -> o.getOrderDate().equals(order.getOrderDate()))
                .filter(o -> o.getOrderStatus().equals("Pending"))
                .max((a, b) -> Integer.compare(a.getOrderId(), b.getOrderId()))
                .orElseThrow(() -> new AssertionError("Test order not found."));
    }

    // Delete test order after each test
    private void cleanupOrder(Order order) throws SQLException {

        if (order != null) {
            OrderRepository repository = new OrderRepository();
            repository.deleteOrder(order.getOrderId());
        }
    }

    @Test
    public void testAddOrder() throws SQLException {

        OrderRepository repository = new OrderRepository();
        Order order = createTestOrder();

        try {
            Order savedOrder = repository.getOrderById(order.getOrderId());

            assertNotNull(savedOrder);
            assertEquals(order.getCustomerId(), savedOrder.getCustomerId());
            assertEquals(order.getOrderStatus(), savedOrder.getOrderStatus());

            System.out.println("Order added successfully!");

        } finally {
            cleanupOrder(order);
        }
    }

    @Test
    public void testGetAllOrders() throws SQLException {

        OrderRepository repository = new OrderRepository();
        Order order = createTestOrder();

        try {
            List<Order> orders = repository.getAllOrders();

            assertNotNull(orders);

            boolean found = orders.stream()
                    .anyMatch(o -> o.getOrderId() == order.getOrderId());

            assertTrue(found);

            System.out.println("Total Orders: " + orders.size());

        } finally {
            cleanupOrder(order);
        }
    }

    @Test
    public void testGetOrderById() throws SQLException {

        OrderRepository repository = new OrderRepository();
        Order order = createTestOrder();

        try {
            Order foundOrder = repository.getOrderById(order.getOrderId());

            assertNotNull(foundOrder);
            assertEquals(order.getOrderId(), foundOrder.getOrderId());

            System.out.println("Order found successfully!");

        } finally {
            cleanupOrder(order);
        }
    }

    @Test
    public void testUpdateOrderStatus() throws SQLException {

        OrderRepository repository = new OrderRepository();
        Order order = createTestOrder();

        try {
            boolean updated = repository.updateOrderStatus(
                order.getOrderId(), "Shipped"
            );

            assertTrue(updated);

            Order updatedOrder = repository.getOrderById(order.getOrderId());

            assertNotNull(updatedOrder);
            assertEquals("Shipped", updatedOrder.getOrderStatus());

            System.out.println("Order status updated successfully!");

        } finally {
            cleanupOrder(order);
        }
    }

    @Test
    public void testDeleteOrder() throws SQLException {

        OrderRepository repository = new OrderRepository();
        Order order = createTestOrder();

        boolean deleted = repository.deleteOrder(order.getOrderId());

        assertTrue(deleted);

        Order deletedOrder = repository.getOrderById(order.getOrderId());

        assertNull(deletedOrder);

        System.out.println("Order deleted successfully!");
    }
}
