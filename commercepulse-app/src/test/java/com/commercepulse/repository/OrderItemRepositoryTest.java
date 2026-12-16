
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.OrderItem;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemRepositoryTest {

    private final OrderItemRepository repository =
            new OrderItemRepository();

    // Get an existing order ID
    private int getExistingOrderId() throws SQLException {

        String sql = "SELECT order_id FROM orders LIMIT 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            assertTrue(resultSet.next(), "At least one order must exist");

            return resultSet.getInt("order_id");
        }
    }

    // Get an existing product ID
    private int getExistingProductId() throws SQLException {

        String sql = "SELECT product_id FROM products LIMIT 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            assertTrue(resultSet.next(), "At least one product must exist");

            return resultSet.getInt("product_id");
        }
    }

    // Create a test order item and return its ID
    private int createTestOrderItem() throws SQLException {

        int orderId = getExistingOrderId();
        int productId = getExistingProductId();

        OrderItem item = new OrderItem(
                0,
                orderId,
                productId,
                987,
                new BigDecimal("123.45")
        );

        repository.addOrderItem(item);

        String sql = "SELECT MAX(order_item_id) AS id FROM order_items "
                + "WHERE order_id = ? AND product_id = ? "
                + "AND quantity = ? AND unit_price = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);
            statement.setInt(2, productId);
            statement.setInt(3, 987);
            statement.setBigDecimal(4, new BigDecimal("123.45"));

            try (ResultSet resultSet = statement.executeQuery()) {

                assertTrue(resultSet.next());

                return resultSet.getInt("id");
            }
        }
    }

    @Test
    void testGetAllOrderItems() throws SQLException {

        List<OrderItem> items = repository.getAllOrderItems();

        assertNotNull(items);

        System.out.println("Total Order Items: " + items.size());
    }

    @Test
    void testGetOrderItemById() throws SQLException {

        int id = createTestOrderItem();

        try {
            OrderItem item = repository.getOrderItemById(id);

            assertNotNull(item);
            assertEquals(id, item.getOrderItemId());

        } finally {
            repository.deleteOrderItem(id);
        }
    }

    @Test
    void testAddOrderItem() throws SQLException {

        int id = createTestOrderItem();

        try {
            OrderItem item = repository.getOrderItemById(id);

            assertNotNull(item);
            assertEquals(987, item.getQuantity());

        } finally {
            repository.deleteOrderItem(id);
        }
    }

    @Test
    void testUpdateOrderItemQuantity() throws SQLException {

        int id = createTestOrderItem();

        try {
            repository.updateOrderItemQuantity(id, 5);

            OrderItem updatedItem = repository.getOrderItemById(id);

            assertNotNull(updatedItem);
            assertEquals(5, updatedItem.getQuantity());

        } finally {
            repository.deleteOrderItem(id);
        }
    }

    @Test
    void testDeleteOrderItem() throws SQLException {

        int id = createTestOrderItem();

        repository.deleteOrderItem(id);

        OrderItem deletedItem = repository.getOrderItemById(id);

        assertNull(deletedItem);
    }
}
