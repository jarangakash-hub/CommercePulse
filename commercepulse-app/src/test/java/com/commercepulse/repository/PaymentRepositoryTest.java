
package com.commercepulse.repository;

import com.commercepulse.model.Payment;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentRepositoryTest {

    private final PaymentRepository repository =
            new PaymentRepository();

    private final LocalDate testDate =
            LocalDate.of(2026, 12, 15);

    // Helper method to find a test payment
    private Payment findTestPayment(BigDecimal amount)
            throws Exception {

        List<Payment> payments = repository.getAllPayments();

        for (Payment payment : payments) {
            if (payment.getOrderId() == 1
                    && payment.getPaymentDate().equals(testDate)
                    && payment.getAmount().compareTo(amount) == 0) {
                return payment;
            }
        }

        return null;
    }

    // 1. Test viewing all payments
    @Test
    public void testGetAllPayments() throws Exception {

        List<Payment> payments = repository.getAllPayments();

        assertNotNull(payments);
        assertFalse(payments.isEmpty());
    }

    // 2. Test searching payment by ID
    @Test
    public void testGetPaymentById() throws Exception {

        BigDecimal amount = new BigDecimal("98765.41");

        Payment newPayment = new Payment(
                0, 1, testDate, amount, "Test", "Pending"
        );

        repository.addPayment(newPayment);

        Payment addedPayment = findTestPayment(amount);

        try {
            assertNotNull(addedPayment);

            Payment foundPayment =
                    repository.getPaymentById(
                            addedPayment.getPaymentId()
                    );

            assertNotNull(foundPayment);
            assertEquals(1, foundPayment.getOrderId());

        } finally {
            if (addedPayment != null) {
                repository.deletePayment(
                        addedPayment.getPaymentId()
                );
            }
        }
    }

    // 3. Test adding a payment
    @Test
    public void testAddPayment() throws Exception {

        BigDecimal amount = new BigDecimal("98765.42");

        Payment newPayment = new Payment(
                0, 1, testDate, amount, "Test", "Pending"
        );

        repository.addPayment(newPayment);

        Payment addedPayment = findTestPayment(amount);

        try {
            assertNotNull(addedPayment);
            assertEquals(amount, addedPayment.getAmount());

        } finally {
            if (addedPayment != null) {
                repository.deletePayment(
                        addedPayment.getPaymentId()
                );
            }
        }
    }

    // 4. Test updating payment status
    @Test
    public void testUpdatePaymentStatus() throws Exception {

        BigDecimal amount = new BigDecimal("98765.43");

        Payment newPayment = new Payment(
                0, 1, testDate, amount, "Test", "Pending"
        );

        repository.addPayment(newPayment);

        Payment addedPayment = findTestPayment(amount);

        try {
            assertNotNull(addedPayment);

            repository.updatePaymentStatus(
                    addedPayment.getPaymentId(), "Paid"
            );

            Payment updatedPayment =
                    repository.getPaymentById(
                            addedPayment.getPaymentId()
                    );

            assertEquals("Paid",
                    updatedPayment.getPaymentStatus());

        } finally {
            if (addedPayment != null) {
                repository.deletePayment(
                        addedPayment.getPaymentId()
                );
            }
        }
    }

    // 5. Test deleting a payment
    @Test
    public void testDeletePayment() throws Exception {

        BigDecimal amount = new BigDecimal("98765.44");

        Payment newPayment = new Payment(
                0, 1, testDate, amount, "Test", "Pending"
        );

        repository.addPayment(newPayment);

        Payment addedPayment = findTestPayment(amount);

        assertNotNull(addedPayment);

        repository.deletePayment(addedPayment.getPaymentId());

        Payment deletedPayment =
                repository.getPaymentById(
                        addedPayment.getPaymentId()
                );

        assertNull(deletedPayment);
    }
}
