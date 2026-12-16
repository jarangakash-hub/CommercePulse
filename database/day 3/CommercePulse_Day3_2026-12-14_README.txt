COMMERCEPULSE — DAILY DEVELOPMENT README
Date: 14 December 2026
Session: Product Management + Customer/Product menu integration
Project: Java + JDBC + MySQL + Maven + JUnit
Project folder:
C:\Users\hp\Documents\creations\CommercePulse\commercepulse-app

============================================================
1. TODAY'S GOAL
============================================================

Continue the CommercePulse project after completing Customer Management.
Build Product Management using the existing MySQL products table, test the
repository methods, and connect Product Management to the main application
menu.

Today's work was done manually, one step at a time.

============================================================
2. DATABASE TABLE STRUCTURES REVIEWED
============================================================

PRODUCTS table:

Column          Type             Meaning
------------------------------------------------------------
product_id      INT              Product primary key
product_name    VARCHAR(100)     Product name
category_id     INT              Category reference; nullable
price           DECIMAL(10,2)    Selling price
cost_price      DECIMAL(10,2)    Product cost price

CATEGORIES table:

Column          Type             Constraint
------------------------------------------------------------
category_id     INT              Primary key, auto-increment
category_name   VARCHAR(100)     NOT NULL, UNIQUE

The products table contains a category_id reference to categories.

Existing products observed in MySQL Workbench:

product_id | product_name | category_id | price     | cost_price
----------------------------------------------------------------
1          | Laptop       | 1           | 55000.00  | 42000.00
2          | Mouse        | 1           | 800.00    | 400.00
3          | Keyboard     | 1           | 1500.00   | 800.00
4          | T-Shirt      | 2           | 700.00    | 300.00
5          | Office Chair | 3           | 6500.00   | 4000.00
6          | SQL Book     | 4           | 500.00    | 200.00

Note: A test product named Wireless Headphones was added from the running
Java application. MySQL assigned it product_id 10 (not 7). Its selling
price was updated to 2800.00 and it was then deleted. The user verified
the deletion. The temporary product should no longer exist.

============================================================
3. SQL QUERIES EXECUTED / USED TODAY
============================================================

A. Inspect the categories table structure:

DESCRIBE categories;

B. Inspect all products:

SELECT * FROM products;

C. Find the Wireless Headphones product:

SELECT product_id, product_name, price
FROM products
WHERE product_name = 'Wireless Headphones';

D. Verify the updated Wireless Headphones price:

SELECT product_id, product_name, price
FROM products
WHERE product_id = 10;

E. Verify the product was deleted:

SELECT * FROM products
WHERE product_id = 10;

Expected after deletion: zero rows.

Also reviewed the actual product and category table column names in
MySQL Workbench before writing Java code.

============================================================
4. JAVA CONCEPTS LEARNED / USED
============================================================

1. Model class:
   Product.java represents one product record from the products table.

2. Java data types:
   - int for product_id.
   - String for product_name.
   - Integer for category_id because category_id can be NULL.
   - BigDecimal for price and cost_price because DECIMAL database values
     should be represented accurately.

3. JDBC:
   - Connection opens a database connection.
   - PreparedStatement executes parameterized SQL.
   - ResultSet reads rows returned by SELECT.
   - executeQuery() is used for SELECT.
   - executeUpdate() is used for INSERT, UPDATE and DELETE.

4. Repository pattern:
   ProductRepository contains database operations separately from the
   main application menu.

5. JUnit:
   Tests check that repository methods work and that returned values are
   correct.

6. try-with-resources:
   JDBC Connection, PreparedStatement and ResultSet resources are closed
   automatically.

7. SQL NULL handling:
   ResultSet.getInt() returns 0 for SQL NULL. Therefore wasNull() is used
   immediately after getInt() to determine whether category_id was NULL.

8. BigDecimal comparison:
   compareTo() is used to compare decimal values without relying on
   BigDecimal scale-sensitive equals() behavior.

============================================================
5. FILE CREATED: Product.java
============================================================

Location:
src/main/java/com/commercepulse/model/Product.java

Code:

package com.commercepulse.model;

import java.math.BigDecimal;

public class Product {

    private int productId;
    private String productName;
    private Integer categoryId;
    private BigDecimal price;
    private BigDecimal costPrice;

    public Product(int productId, String productName,
                   Integer categoryId, BigDecimal price,
                   BigDecimal costPrice) {

        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.price = price;
        this.costPrice = costPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }
}

Explanation:
The constructor receives product details and stores them in the object's
fields. Getter methods allow other classes to read the values.

============================================================
6. FILE CREATED: ProductRepository.java
============================================================

Location:
src/main/java/com/commercepulse/repository/ProductRepository.java

Code:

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

Repository methods completed:
- getAllProducts()
- getProductById(int productId)
- addProduct(Product product)
- updateProductPrice(int productId, BigDecimal newPrice)
- deleteProduct(int productId)

============================================================
7. FILE CREATED: ProductRepositoryTest.java
============================================================

Location:
src/test/java/com/commercepulse/repository/ProductRepositoryTest.java

The test file contains four tests. The full combined version is below.

Code:

package com.commercepulse.repository;

import com.commercepulse.model.Product;
import org.junit.Test;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import static org.junit.Assert.*;

public class ProductRepositoryTest {

    private final ProductRepository repository =
            new ProductRepository();

    @Test
    public void testGetAllProducts() throws SQLException {

        List<Product> products = repository.getAllProducts();

        assertNotNull(products);

        for (Product product : products) {
            System.out.println("----------------------");
            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
            System.out.println("Category ID: " + product.getCategoryId());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Cost Price: " + product.getCostPrice());
        }

        System.out.println("Total Products: " + products.size());
    }

    @Test
    public void testGetProductById() throws SQLException {

        List<Product> products = repository.getAllProducts();

        assertFalse("No products available to test.", products.isEmpty());

        int productId = products.get(0).getProductId();

        Product product = repository.getProductById(productId);

        assertNotNull(product);

        System.out.println("Found Product: " + product.getProductName());
    }

    @Test
    public void testAddProduct() throws SQLException {

        String testName = "Test Product " + System.currentTimeMillis();

        Product product = new Product(
                0,
                testName,
                4,
                new BigDecimal("1200.00"),
                new BigDecimal("800.00")
        );

        boolean result = repository.addProduct(product);

        assertTrue("Product should be added successfully.", result);

        System.out.println("Product added successfully: " + testName);

        // Find the temporary product and remove it
        for (Product savedProduct : repository.getAllProducts()) {

            if (savedProduct.getProductName().equals(testName)) {

                assertTrue(repository.deleteProduct(
                        savedProduct.getProductId()
                ));

                System.out.println("Temporary test product deleted.");
                return;
            }
        }

        fail("Added product could not be found.");
    }

    @Test
    public void testUpdateProductPrice() throws SQLException {

        String testName = "Price Test " + System.currentTimeMillis();

        Product product = new Product(
                0,
                testName,
                4,
                new BigDecimal("1200.00"),
                new BigDecimal("800.00")
        );

        assertTrue(repository.addProduct(product));

        try {
            Product savedProduct = null;

            for (Product p : repository.getAllProducts()) {
                if (p.getProductName().equals(testName)) {
                    savedProduct = p;
                    break;
                }
            }

            assertNotNull(savedProduct);

            boolean updated = repository.updateProductPrice(
                    savedProduct.getProductId(),
                    new BigDecimal("1500.00")
            );

            assertTrue(updated);

            Product updatedProduct = repository.getProductById(
                    savedProduct.getProductId()
            );

            assertEquals(
                    0,
                    new BigDecimal("1500.00").compareTo(
                            updatedProduct.getPrice()
                    )
            );

            System.out.println("Product price updated successfully!");

        } finally {
            for (Product p : repository.getAllProducts()) {
                if (p.getProductName().equals(testName)) {
                    repository.deleteProduct(p.getProductId());
                    break;
                }
            }
        }
    }

    @Test
    public void testDeleteProduct() throws SQLException {

        String testName = "Delete Test " + System.currentTimeMillis();

        Product product = new Product(
                0,
                testName,
                4,
                new BigDecimal("1000.00"),
                new BigDecimal("600.00")
        );

        assertTrue(repository.addProduct(product));

        int productId = -1;

        for (Product p : repository.getAllProducts()) {
            if (p.getProductName().equals(testName)) {
                productId = p.getProductId();
                break;
            }
        }

        assertTrue("Product should be found.", productId > 0);

        try {
            boolean deleted = repository.deleteProduct(productId);

            assertTrue("Product should be deleted.", deleted);

            Product deletedProduct = repository.getProductById(productId);

            assertNull("Deleted product should not exist.", deletedProduct);

            System.out.println("Product deleted successfully!");

        } finally {
            // Safety cleanup if the test fails before deletion
            if (repository.getProductById(productId) != null) {
                repository.deleteProduct(productId);
            }
        }
    }
}

Test topics:
- assertNotNull()
- assertFalse()
- assertTrue()
- assertEquals()
- assertNull()
- fail()
- Temporary test records are created and cleaned up.
- System.currentTimeMillis() makes test product names unique.

============================================================
8. MAIN APPLICATION UPDATED: App.java
============================================================

Location:
src/main/java/com/commercepulse/App.java

Today's change:
The existing Customer Management menu was preserved. ProductRepository
and Product model were imported and Product Management operations were
added to the main menu.

Menu:

================================
        COMMERCEPULSE
================================
CUSTOMER MANAGEMENT
1. View All Customers
2. Search Customer by ID
3. Add New Customer
4. Update Customer City
5. Delete Customer

PRODUCT MANAGEMENT
6. View All Products
7. Search Product by ID
8. Add New Product
9. Update Product Price
10. Delete Product

11. Exit
================================

Important App.java imports:

import com.commercepulse.model.Customer;
import com.commercepulse.model.Product;
import com.commercepulse.repository.CustomerRepository;
import com.commercepulse.repository.ProductRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

The application creates both repositories:

private static final CustomerRepository customerRepository =
        new CustomerRepository();

private static final ProductRepository productRepository =
        new ProductRepository();

Product menu operations call:
- viewAllProducts()
- searchProduct()
- addProduct()
- updateProductPrice()
- deleteProduct()

Product display shows:
- Product ID
- Product Name
- Category ID
- Selling Price
- Cost Price

Product add prompts for product name, category ID, selling price and
cost price. Entering category ID 0 is treated as no category (NULL).

============================================================
9. TERMINAL COMMANDS RUN TODAY
============================================================

A. Compile the project after creating ProductRepository:

mvn clean compile

Result: BUILD SUCCESS.

B. Run all tests after creating ProductRepositoryTest:

mvn clean test

First attempt:
BUILD FAILURE because ProductRepositoryTest.java had invalid content
or misplaced text before the package/import declarations.

Fix:
Selected all content in ProductRepositoryTest.java, replaced it with
the complete Java class, saved the file, and ran the tests again.

Result after fix: BUILD SUCCESS.

C. Run tests after adding the Add Product test:

mvn clean test

Result: BUILD SUCCESS.

D. Run tests after adding the Update Product Price test:

mvn clean test

Result: BUILD SUCCESS.

E. Run tests after adding the Delete Product test:

mvn clean test

Result: User confirmed success.

F. Compile updated main application:

mvn clean compile

Result: BUILD SUCCESS.

G. Run the CommercePulse menu:

mvn exec:java "-Dexec.mainClass=com.commercepulse.App"

Result: Application launched and menu displayed.

Note:
Maven displayed a compiler warning that source/target 17 was used without
setting the system modules path and recommended --release 17. This was a
warning, not a build failure. It can be cleaned up later in pom.xml.

============================================================
10. MANUAL APPLICATION TESTS COMPLETED
============================================================

The user launched the Java application and tested:

1. Option 6 — View All Products:
   Confirmed the existing products were displayed.

2. Option 7 — Search Product by ID:
   Entered ID 1.
   Laptop was displayed correctly:
   Product ID: 1
   Product Name: Laptop
   Category ID: 1
   Selling Price: 55000.00
   Cost Price: 42000.00

3. Option 8 — Add New Product:
   Entered:
   Product Name: Wireless Headphones
   Category ID: 4
   Selling Price: 2500
   Cost Price: 1600
   Product was added successfully and verified in MySQL.

4. Option 9 — Update Product Price:
   First tried ID 7, but application returned Product not found.
   Queried MySQL and discovered the generated ID was 10.
   Retried with ID 10 and new selling price 2800.
   Update succeeded and was verified.

5. Option 10 — Delete Product:
   Entered ID 10 and confirmed yes.
   Product deleted successfully.
   Verified with SELECT query that product_id 10 returned zero rows.

============================================================
11. IMPORTANT DEBUGGING LESSONS
============================================================

A. Java compilation error in ProductRepositoryTest.java:

Error:
class, interface, enum, or record expected

Cause:
The test source file had invalid text or structure before/around the
package/import declarations.

Fix:
Replace the entire file with a clean Java class starting with:
package com.commercepulse.repository;

Then save and run:
mvn clean test

B. Product ID assumption:

The newly inserted Wireless Headphones record received ID 10, not 7.
Never assume an AUTO_INCREMENT ID. Query the database to find the actual
generated ID.

C. Database foreign key / category:

The product test used category ID 4, which existed in the categories
table. Always use a valid category ID or NULL.

D. Product price:

Use BigDecimal for MySQL DECIMAL columns, not float or double.

============================================================
12. CURRENT PROJECT STRUCTURE
============================================================

commercepulse-app
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── commercepulse
    │               ├── App.java
    │               ├── config
    │               │   └── DatabaseConnection.java
    │               ├── model
    │               │   ├── Customer.java
    │               │   └── Product.java
    │               └── repository
    │                   ├── CustomerRepository.java
    │                   └── ProductRepository.java
    └── test
        └── java
            └── com
                └── commercepulse
                    ├── config
                    │   └── DatabaseConnectionTest.java
                    └── repository
                        ├── CustomerRepositoryTest.java
                        └── ProductRepositoryTest.java

============================================================
13. COMPLETION CHECKLIST
============================================================

[COMPLETED] Reviewed products table structure.
[COMPLETED] Reviewed categories table structure.
[COMPLETED] Created Product.java.
[COMPLETED] Created ProductRepository.java.
[COMPLETED] Implemented getAllProducts().
[COMPLETED] Implemented getProductById().
[COMPLETED] Implemented addProduct().
[COMPLETED] Implemented updateProductPrice().
[COMPLETED] Implemented deleteProduct().
[COMPLETED] Created ProductRepositoryTest.java.
[COMPLETED] Tested viewing products.
[COMPLETED] Tested searching products.
[COMPLETED] Tested adding products.
[COMPLETED] Tested updating product prices.
[COMPLETED] Tested deleting products.
[COMPLETED] Integrated Product Management into App.java.
[COMPLETED] Compiled the updated project.
[COMPLETED] Launched the main application.
[COMPLETED] Manually tested Product Management menu options 6–10.

Customer Management was completed in the earlier session and remains
integrated in the application menu:
View, Search, Add, Update City and Delete.

============================================================
14. NEXT SESSION — 15 DECEMBER 2026
============================================================

Next module: CATEGORY MANAGEMENT.

First step:
Open MySQL Workbench and run:

SELECT * FROM categories;

Send the result so we can inspect the actual category records.

Then proceed slowly:
1. Create Category.java.
2. Create CategoryRepository.java.
3. Implement view/search/add/update/delete as appropriate.
4. Create JUnit tests.
5. Integrate Category Management into App.java.
6. Test the menu manually.

Do not repeat today's Product Management work; it is completed.

============================================================
15. IMPORTANT SECURITY NOTE FOR FUTURE GITHUB UPLOAD
============================================================

Before publishing CommercePulse to GitHub:
- Do not commit database passwords.
- Move credentials out of Java source code into environment variables
  or an external configuration file.
- Add secrets/config files to .gitignore.
- Change the development database password because it has appeared in
  the conversation and source-code examples.
- Keep only safe example configuration in the public repository.

END OF TODAY'S SESSION NOTES
