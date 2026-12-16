
package com.commercepulse.repository;

import org.junit.Test;

import com.commercepulse.model.Category;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertEquals;

public class CategoryRepositoryTest {

    // Helper method to create a temporary category
    private Category createTestCategory() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        String name = "Test-" + UUID.randomUUID();

        Category category = new Category(0, name);

        boolean added = repository.addCategory(category);

        assertTrue(added);

        return repository.getAllCategories()
                .stream()
                .filter(c -> c.getCategoryName().equals(name))
                .findFirst()
                .orElse(null);
    }

    // Helper method to clean up temporary categories
    private void cleanupCategory(Category category)
            throws SQLException {

        if (category != null) {

            CategoryRepository repository =
                    new CategoryRepository();

            Category existing = repository.getCategoryById(
                    category.getCategoryId()
            );

            if (existing != null) {
                repository.deleteCategory(
                        category.getCategoryId()
                );
            }
        }
    }

    // 1. Test Add Category
    @Test
    public void testAddCategory() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        Category category = createTestCategory();

        try {

            assertNotNull(category);

            Category savedCategory =
                    repository.getCategoryById(
                            category.getCategoryId()
                    );

            assertNotNull(savedCategory);

            assertEquals(
                    category.getCategoryName(),
                    savedCategory.getCategoryName()
            );

            System.out.println("Category added successfully!");

        } finally {
            cleanupCategory(category);
        }
    }

    // 2. Test View All Categories
    @Test
    public void testGetAllCategories() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        Category category = createTestCategory();

        try {

            List<Category> categories =
                    repository.getAllCategories();

            assertNotNull(categories);

            assertTrue(categories.size() > 0);

            boolean found = categories.stream()
                    .anyMatch(c -> c.getCategoryId()
                            == category.getCategoryId());

            assertTrue(found);

            System.out.println(
                    "Total Categories: " + categories.size()
            );

        } finally {
            cleanupCategory(category);
        }
    }

    // 3. Test Search Category by ID
    @Test
    public void testGetCategoryById() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        Category category = createTestCategory();

        try {

            Category foundCategory =
                    repository.getCategoryById(
                            category.getCategoryId()
                    );

            assertNotNull(foundCategory);

            assertEquals(
                    category.getCategoryName(),
                    foundCategory.getCategoryName()
            );

            System.out.println(
                    "Category found: "
                    + foundCategory.getCategoryName()
            );

        } finally {
            cleanupCategory(category);
        }
    }

    // 4. Test Update Category Name
    @Test
    public void testUpdateCategoryName() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        Category category = createTestCategory();

        String updatedName = "Updated-" + UUID.randomUUID();

        try {

            boolean updated =
                    repository.updateCategoryName(
                            category.getCategoryId(),
                            updatedName
                    );

            assertTrue(updated);

            Category updatedCategory =
                    repository.getCategoryById(
                            category.getCategoryId()
                    );

            assertNotNull(updatedCategory);

            assertEquals(
                    updatedName,
                    updatedCategory.getCategoryName()
            );

            System.out.println(
                    "Category updated successfully!"
            );

        } finally {
            cleanupCategory(category);
        }
    }

    // 5. Test Delete Category
    @Test
    public void testDeleteCategory() throws SQLException {

        CategoryRepository repository = new CategoryRepository();

        Category category = createTestCategory();

        try {

            boolean deleted =
                    repository.deleteCategory(
                            category.getCategoryId()
                    );

            assertTrue(deleted);

            Category deletedCategory =
                    repository.getCategoryById(
                            category.getCategoryId()
                    );

            assertNull(deletedCategory);

            System.out.println(
                    "Category deleted successfully!"
            );

        } finally {
            cleanupCategory(category);
        }
    }
}
