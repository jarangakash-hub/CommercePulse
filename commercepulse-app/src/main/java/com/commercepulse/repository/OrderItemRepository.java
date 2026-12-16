
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class OrderItemRepository {

    // 1. View all order items
    public List<OrderItem> getAllOrderItems() throws SQLException {

        List<OrderItem> orderItems = new ArrayList<>();

        String sql = "SELECT * FROM order_items";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                OrderItem item = new OrderItem(
                        resultSet.getInt("order_item_id"),
                        resultSet.getInt("order_id"),
                        resultSet.getInt("product_id"),
                        resultSet.getInt("quantity"),
                        resultSet.getBigDecimal("unit_price")
                );

                orderItems.add(item);
            }
        }

        return orderItems;
    }

    // 2. Search order item by ID
    public OrderItem getOrderItemById(int orderItemId)
            throws SQLException {

        String sql = "SELECT * FROM order_items WHERE order_item_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderItemId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new OrderItem(
                            resultSet.getInt("order_item_id"),
                            resultSet.getInt("order_id"),
                            resultSet.getInt("product_id"),
                            resultSet.getInt("quantity"),
                            resultSet.getBigDecimal("unit_price")
                    );
                }
            }
        }

        return null;
    }

    // 3. Add new order item
    public void addOrderItem(OrderItem item) throws SQLException {

        String sql = "INSERT INTO order_items "
                + "(order_id, product_id, quantity, unit_price) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, item.getOrderId());
            statement.setInt(2, item.getProductId());
            statement.setInt(3, item.getQuantity());
            statement.setBigDecimal(4, item.getUnitPrice());

            statement.executeUpdate();

            System.out.println("Order item added successfully!");
        }
    }

    // 4. Update order item quantity
    public void updateOrderItemQuantity(
            int orderItemId, int newQuantity) throws SQLException {

        String sql = "UPDATE order_items SET quantity = ? "
                + "WHERE order_item_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, newQuantity);
            statement.setInt(2, orderItemId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Order item quantity updated successfully!");
            } else {
                System.out.println("Order item not found!");
            }
        }
    }

    // 5. Delete order item
    public void deleteOrderItem(int orderItemId) throws SQLException {

        String sql = "DELETE FROM order_items WHERE order_item_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderItemId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Order item deleted successfully!");
            } else {
                System.out.println("Order item not found!");
            }
        }
    }
}
