
package com.commercepulse.repository;

import com.commercepulse.config.DatabaseConnection;
import com.commercepulse.model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository {

    // 1. View All Categories
    public List<Category> getAllCategories() throws SQLException {

        List<Category> categories = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Category category = new Category(
                        resultSet.getInt("category_id"),
                        resultSet.getString("category_name")
                );

                categories.add(category);
            }
        }

        return categories;
    }

    // 2. Search Category by ID
    public Category getCategoryById(int categoryId)
            throws SQLException {

        String sql =
                "SELECT * FROM categories WHERE category_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Category(
                            resultSet.getInt("category_id"),
                            resultSet.getString("category_name")
                    );
                }
            }
        }

        return null;
    }

    // 3. Add New Category
    public boolean addCategory(Category category) throws SQLException {

        String sql =
                "INSERT INTO categories (category_name) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, category.getCategoryName());

            return statement.executeUpdate() > 0;
        }
    }

    // 4. Update Category Name
    public boolean updateCategoryName(
            int categoryId, String newName) throws SQLException {

        String sql =
                "UPDATE categories SET category_name = ? WHERE category_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, newName);
            statement.setInt(2, categoryId);

            return statement.executeUpdate() > 0;
        }
    }

    // 5. Delete Category
    public boolean deleteCategory(int categoryId) throws SQLException {

        String sql =
                "DELETE FROM categories WHERE category_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            return statement.executeUpdate() > 0;
        }
    }
}
