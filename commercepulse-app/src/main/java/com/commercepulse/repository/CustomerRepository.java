package com.commercepulse.repository;
import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    public List<Customer> getAllCustomers() throws SQLException {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Customer customer = new Customer(
                    resultSet.getInt("customer_id"),
                    resultSet.getString("customer_name"),
                    resultSet.getString("email"),
                    resultSet.getString("city"),
                    resultSet.getDate("registration_date") != null
                        ? resultSet.getDate("registration_date").toLocalDate()
                        : null
                );

                customers.add(customer);
            }
        }

        return customers;
    }
    public Customer getCustomerById(int customerId) throws SQLException {

    String sql = "SELECT * FROM customers WHERE customer_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, customerId);

        try (ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                return new Customer(
                    resultSet.getInt("customer_id"),
                    resultSet.getString("customer_name"),
                    resultSet.getString("email"),
                    resultSet.getString("city"),
                    resultSet.getDate("registration_date") != null
                        ? resultSet.getDate("registration_date").toLocalDate()
                        : null
                );
            }
        }
    }

    return null;
}
public boolean addCustomer(Customer customer) throws SQLException {

    String sql = "INSERT INTO customers "
            + "(customer_name, email, city, registration_date) "
            + "VALUES (?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customer.getCustomerName());
        statement.setString(2, customer.getEmail());
        statement.setString(3, customer.getCity());

        if (customer.getRegistrationDate() != null) {
            statement.setDate(4,
                    java.sql.Date.valueOf(customer.getRegistrationDate()));
        } else {
            statement.setNull(4, java.sql.Types.DATE);
        }

        return statement.executeUpdate() > 0;
    }
}
public boolean updateCustomerCity(int customerId, String newCity)
        throws SQLException {

    String sql = "UPDATE customers SET city = ? WHERE customer_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, newCity);
        statement.setInt(2, customerId);

        return statement.executeUpdate() > 0;
    }
}
public boolean deleteCustomer(int customerId) throws SQLException {

    String sql = "DELETE FROM customers WHERE customer_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, customerId);

        return statement.executeUpdate() > 0;
    }
}
}
