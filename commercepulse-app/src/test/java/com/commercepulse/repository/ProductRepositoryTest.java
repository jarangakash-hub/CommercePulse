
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
