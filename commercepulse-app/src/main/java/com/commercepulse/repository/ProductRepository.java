package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    // 1. View all products
    public List<Product> getAllProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int categoryValue = resultSet.getInt("category_id");

                Integer categoryId = resultSet.wasNull()
                        ? null : categoryValue;

                Product product = new Product(
                        resultSet.getInt("product_id"),
                        resultSet.getString("product_name"),
                        categoryId,
                        resultSet.getBigDecimal("price"),
                        resultSet.getBigDecimal("cost_price")
                );

                products.add(product);
            }
        }

        return products;
    }

    // 2. Search product by ID
    public Product getProductById(int productId) throws SQLException {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    int categoryValue = resultSet.getInt("category_id");

                    Integer categoryId = resultSet.wasNull()
                            ? null : categoryValue;

                    return new Product(
                            resultSet.getInt("product_id"),
                            resultSet.getString("product_name"),
                            categoryId,
                            resultSet.getBigDecimal("price"),
                            resultSet.getBigDecimal("cost_price")
                    );
                }
            }
        }

        return null;
    }

    // 3. Add a new product
    public boolean addProduct(Product product) throws SQLException {

        String sql = "INSERT INTO products " +
                "(product_name, category_id, price, cost_price) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getProductName());

            if (product.getCategoryId() == null) {
                statement.setNull(2, Types.INTEGER);
            } else {
                statement.setInt(2, product.getCategoryId());
            }

            statement.setBigDecimal(3, product.getPrice());
            statement.setBigDecimal(4, product.getCostPrice());

            return statement.executeUpdate() > 0;
        }
    }

    // 4. Update product price
    public boolean updateProductPrice(
            int productId, java.math.BigDecimal newPrice)
            throws SQLException {

        String sql = "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setBigDecimal(1, newPrice);
            statement.setInt(2, productId);

            return statement.executeUpdate() > 0;
        }
    }

    // 5. Delete product
    public boolean deleteProduct(int productId) throws SQLException {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            return statement.executeUpdate() > 0;
        }
    }
}
