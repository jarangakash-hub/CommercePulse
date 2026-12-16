package com.commercepulse.repository;
import org.junit.Test;

import com.commercepulse.model.Customer;

import java.sql.SQLException;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;


public class CustomerRepositoryTest {
@Test
public void testDeleteCustomer() throws SQLException {

    CustomerRepository repository = new CustomerRepository();

    Customer customer = new Customer(
            0,
            "DeleteTest",
            "delete.test@gmail.com",
            "Bengaluru",
            java.time.LocalDate.now()
    );

    boolean added = repository.addCustomer(customer);

    assertTrue(added);

    Customer savedCustomer =
            repository.getAllCustomers()
                    .stream()
                    .filter(c -> c.getEmail().equals("delete.test@gmail.com"))
                    .findFirst()
                    .orElse(null);

    assertNotNull(savedCustomer);

    boolean deleted =
            repository.deleteCustomer(savedCustomer.getCustomerId());

    assertTrue(deleted);

    System.out.println("Customer added and deleted successfully!");
}
}
