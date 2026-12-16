
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    // 1. View all payments
    public List<Payment> getAllPayments() throws SQLException {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM payments";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Payment payment = new Payment(
                        resultSet.getInt("payment_id"),
                        resultSet.getInt("order_id"),
                        resultSet.getDate("payment_date").toLocalDate(),
                        resultSet.getBigDecimal("amount"),
                        resultSet.getString("payment_method"),
                        resultSet.getString("payment_status")
                );

                payments.add(payment);
            }
        }

        return payments;
    }

    // 2. Search payment by ID
    public Payment getPaymentById(int paymentId) throws SQLException {

        String sql = "SELECT * FROM payments WHERE payment_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Payment(
                            resultSet.getInt("payment_id"),
                            resultSet.getInt("order_id"),
                            resultSet.getDate("payment_date").toLocalDate(),
                            resultSet.getBigDecimal("amount"),
                            resultSet.getString("payment_method"),
                            resultSet.getString("payment_status")
                    );
                }
            }
        }

        return null;
    }

    // 3. Add new payment
    public void addPayment(Payment payment) throws SQLException {

        String sql = "INSERT INTO payments " +
                "(order_id, payment_date, amount, payment_method, payment_status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getOrderId());
            statement.setDate(2, Date.valueOf(payment.getPaymentDate()));
            statement.setBigDecimal(3, payment.getAmount());
            statement.setString(4, payment.getPaymentMethod());
            statement.setString(5, payment.getPaymentStatus());

            statement.executeUpdate();
        }
    }

    // 4. Update payment status
    public void updatePaymentStatus(int paymentId, String paymentStatus)
            throws SQLException {

        String sql = "UPDATE payments SET payment_status = ? " +
                "WHERE payment_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, paymentStatus);
            statement.setInt(2, paymentId);

            statement.executeUpdate();
        }
    }

    // 5. Delete payment
    public void deletePayment(int paymentId) throws SQLException {

        String sql = "DELETE FROM payments WHERE payment_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            statement.executeUpdate();
        }
    }
}
