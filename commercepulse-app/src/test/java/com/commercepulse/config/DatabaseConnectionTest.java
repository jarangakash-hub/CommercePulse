
package com.commercepulse.config;

import org.junit.Test;
import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertFalse;

public class DatabaseConnectionTest {

    @Test
    public void testDatabaseConnection() throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection()) {

            assertNotNull(connection);
            assertFalse(connection.isClosed());

            System.out.println("CommercePulse connected to MySQL successfully!");
        }
    }
}
