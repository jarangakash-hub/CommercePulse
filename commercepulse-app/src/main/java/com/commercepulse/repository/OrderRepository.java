
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

    // 1. View all orders
    public List<Order> getAllOrders() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Order order = new Order(
                    resultSet.getInt("order_id"),
                    resultSet.getInt("customer_id"),
                    resultSet.getDate("order_date").toLocalDate(),
                    resultSet.getString("order_status")
                );

                orders.add(order);
            }
        }

        return orders;
    }

    // 2. Search order by ID
    public Order getOrderById(int orderId) throws SQLException {

        String sql = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Order(
                        resultSet.getInt("order_id"),
                        resultSet.getInt("customer_id"),
                        resultSet.getDate("order_date").toLocalDate(),
                        resultSet.getString("order_status")
                    );
                }
            }
        }

        return null;
    }

    // 3. Add new order
    public boolean addOrder(Order order) throws SQLException {

        String sql = "INSERT INTO orders (customer_id, order_date, order_status) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, order.getCustomerId());
            statement.setDate(2, Date.valueOf(order.getOrderDate()));
            statement.setString(3, order.getOrderStatus());

            return statement.executeUpdate() > 0;
        }
    }

    // 4. Update order status
    public boolean updateOrderStatus(int orderId, String status) throws SQLException {

        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setInt(2, orderId);

            return statement.executeUpdate() > 0;
        }
    }

    // 5. Delete order
    public boolean deleteOrder(int orderId) throws SQLException {

        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            return statement.executeUpdate() > 0;
        }
    }
}
