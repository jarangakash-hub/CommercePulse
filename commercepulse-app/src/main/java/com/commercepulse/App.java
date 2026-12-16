
package com.commercepulse;

import com.commercepulse.model.Customer;
import com.commercepulse.model.Product;
import com.commercepulse.model.Category;
import com.commercepulse.model.Order;
import com.commercepulse.model.OrderItem;
import com.commercepulse.model.Payment;

import com.commercepulse.repository.CustomerRepository;
import com.commercepulse.repository.ProductRepository;
import com.commercepulse.repository.CategoryRepository;
import com.commercepulse.repository.OrderRepository;
import com.commercepulse.repository.OrderItemRepository;
import com.commercepulse.repository.PaymentRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CustomerRepository customerRepository =
            new CustomerRepository();

    private static final ProductRepository productRepository =
            new ProductRepository();

    private static final CategoryRepository categoryRepository =
            new CategoryRepository();

    private static final OrderRepository orderRepository =
            new OrderRepository();

    private static final OrderItemRepository orderItemRepository =
            new OrderItemRepository();

    private static final PaymentRepository paymentRepository =
            new PaymentRepository();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("        COMMERCEPULSE");
            System.out.println("================================");

            System.out.println("\nCUSTOMER MANAGEMENT");
            System.out.println("1. View All Customers");
            System.out.println("2. Search Customer by ID");
            System.out.println("3. Add New Customer");
            System.out.println("4. Update Customer City");
            System.out.println("5. Delete Customer");

            System.out.println("\nPRODUCT MANAGEMENT");
            System.out.println("6. View All Products");
            System.out.println("7. Search Product by ID");
            System.out.println("8. Add New Product");
            System.out.println("9. Update Product Price");
            System.out.println("10. Delete Product");

            System.out.println("\nCATEGORY MANAGEMENT");
            System.out.println("11. View All Categories");
            System.out.println("12. Search Category by ID");
            System.out.println("13. Add New Category");
            System.out.println("14. Update Category Name");
            System.out.println("15. Delete Category");

            System.out.println("\nORDER MANAGEMENT");
            System.out.println("16. View All Orders");
            System.out.println("17. Search Order by ID");
            System.out.println("18. Add New Order");
            System.out.println("19. Update Order Status");
            System.out.println("20. Delete Order");

            System.out.println("\n21. Reserved");

            System.out.println("\nORDER ITEM MANAGEMENT");
            System.out.println("22. View All Order Items");
            System.out.println("23. Search Order Item by ID");
            System.out.println("24. Add New Order Item");
            System.out.println("25. Update Order Item Quantity");
            System.out.println("26. Delete Order Item");

            System.out.println("\nPAYMENT MANAGEMENT");
            System.out.println("28. View All Payments");
            System.out.println("29. Search Payment by ID");
            System.out.println("30. Add New Payment");
            System.out.println("31. Update Payment Status");
            System.out.println("32. Delete Payment");

            System.out.println("\n33. Exit");

            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1:
                        viewAllCustomers();
                        break;
                    case 2:
                        searchCustomer();
                        break;
                    case 3:
                        addCustomer();
                        break;
                    case 4:
                        updateCustomerCity();
                        break;
                    case 5:
                        deleteCustomer();
                        break;

                    case 6:
                        viewAllProducts();
                        break;
                    case 7:
                        searchProduct();
                        break;
                    case 8:
                        addProduct();
                        break;
                    case 9:
                        updateProductPrice();
                        break;
                    case 10:
                        deleteProduct();
                        break;

                    case 11:
                        viewAllCategories();
                        break;
                    case 12:
                        searchCategory();
                        break;
                    case 13:
                        addCategory();
                        break;
                    case 14:
                        updateCategoryName();
                        break;
                    case 15:
                        deleteCategory();
                        break;

                    case 16:
                        viewAllOrders();
                        break;
                    case 17:
                        searchOrder();
                        break;
                    case 18:
                        addOrder();
                        break;
                    case 19:
                        updateOrderStatus();
                        break;
                    case 20:
                        deleteOrder();
                        break;

                    case 21:
                        System.out.println("This option is reserved.");
                        break;

                    case 22:
                        viewAllOrderItems();
                        break;
                    case 23:
                        searchOrderItem();
                        break;
                    case 24:
                        addOrderItem();
                        break;
                    case 25:
                        updateOrderItemQuantity();
                        break;
                    case 26:
                        deleteOrderItem();
                        break;

                    case 28:
                        viewAllPayments();
                        break;
                    case 29:
                        searchPayment();
                        break;
                    case 30:
                        addPayment();
                        break;
                    case 31:
                        updatePaymentStatus();
                        break;
                    case 32:
                        deletePayment();
                        break;

                    case 33:
                        System.out.println(
                                "Thank you for using CommercePulse!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }

        } while (choice != 33);

        scanner.close();
    }

    // CUSTOMER MANAGEMENT

    private static void viewAllCustomers() throws SQLException {

        List<Customer> customers =
                customerRepository.getAllCustomers();

        System.out.println("\n===== CUSTOMER DETAILS =====");

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            displayCustomer(customer);
        }

        System.out.println("Total Customers: " + customers.size());
    }

    private static void searchCustomer() throws SQLException {

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Customer customer =
                customerRepository.getCustomerById(id);

        if (customer != null) {
            displayCustomer(customer);
        } else {
            System.out.println("Customer not found.");
        }
    }

    private static void addCustomer() throws SQLException {

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        System.out.print("Enter Registration Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        Customer customer = new Customer(
                0, name, email, city, date
        );

        boolean result = customerRepository.addCustomer(customer);

        System.out.println(result
                ? "Customer added successfully!"
                : "Customer could not be added.");
    }

    private static void updateCustomerCity() throws SQLException {

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New City: ");
        String city = scanner.nextLine();

        boolean result =
                customerRepository.updateCustomerCity(id, city);

        System.out.println(result
                ? "Customer city updated successfully!"
                : "Customer not found.");
    }

    private static void deleteCustomer() throws SQLException {

        System.out.print("Enter Customer ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean result = customerRepository.deleteCustomer(id);

            System.out.println(result
                    ? "Customer deleted successfully!"
                    : "Customer not found.");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayCustomer(Customer customer) {

        System.out.println("-----------------------------");
        System.out.println("Customer ID: " + customer.getCustomerId());
        System.out.println("Name: " + customer.getCustomerName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("City: " + customer.getCity());
        System.out.println("Registration Date: "
                + customer.getRegistrationDate());
        System.out.println("-----------------------------");
    }

    // PRODUCT MANAGEMENT

    private static void viewAllProducts() throws SQLException {

        List<Product> products = productRepository.getAllProducts();

        System.out.println("\n===== PRODUCT DETAILS =====");

        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        for (Product product : products) {
            displayProduct(product);
        }

        System.out.println("Total Products: " + products.size());
    }

    private static void searchProduct() throws SQLException {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Product product = productRepository.getProductById(id);

        if (product != null) {
            displayProduct(product);
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void addProduct() throws SQLException {

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Category ID (0 for no category): ");
        int categoryInput = scanner.nextInt();

        Integer categoryId = categoryInput == 0
                ? null : categoryInput;

        System.out.print("Enter Selling Price: ");
        BigDecimal price = scanner.nextBigDecimal();

        System.out.print("Enter Cost Price: ");
        BigDecimal costPrice = scanner.nextBigDecimal();
        scanner.nextLine();

        Product product = new Product(
                0, name, categoryId, price, costPrice
        );

        boolean result = productRepository.addProduct(product);

        System.out.println(result
                ? "Product added successfully!"
                : "Product could not be added.");
    }

    private static void updateProductPrice() throws SQLException {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter New Selling Price: ");
        BigDecimal newPrice = scanner.nextBigDecimal();
        scanner.nextLine();

        boolean result =
                productRepository.updateProductPrice(id, newPrice);

        System.out.println(result
                ? "Product price updated successfully!"
                : "Product not found.");
    }

    private static void deleteProduct() throws SQLException {

        System.out.print("Enter Product ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean result = productRepository.deleteProduct(id);

            System.out.println(result
                    ? "Product deleted successfully!"
                    : "Product not found.");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayProduct(Product product) {

        System.out.println("-----------------------------");
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Category ID: " + product.getCategoryId());
        System.out.println("Selling Price: " + product.getPrice());
        System.out.println("Cost Price: " + product.getCostPrice());
        System.out.println("-----------------------------");
    }

    // CATEGORY MANAGEMENT

    private static void viewAllCategories() throws SQLException {

        List<Category> categories =
                categoryRepository.getAllCategories();

        System.out.println("\n===== CATEGORY DETAILS =====");

        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }

        for (Category category : categories) {
            displayCategory(category);
        }

        System.out.println("Total Categories: " + categories.size());
    }

    private static void searchCategory() throws SQLException {

        System.out.print("Enter Category ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Category category =
                categoryRepository.getCategoryById(id);

        if (category != null) {
            displayCategory(category);
        } else {
            System.out.println("Category not found.");
        }
    }

    private static void addCategory() throws SQLException {

        System.out.print("Enter Category Name: ");
        String name = scanner.nextLine();

        Category category = new Category(0, name);

        boolean result =
                categoryRepository.addCategory(category);

        System.out.println(result
                ? "Category added successfully!"
                : "Category could not be added.");
    }

    private static void updateCategoryName() throws SQLException {

        System.out.print("Enter Category ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Category Name: ");
        String newName = scanner.nextLine();

        boolean result =
                categoryRepository.updateCategoryName(id, newName);

        System.out.println(result
                ? "Category name updated successfully!"
                : "Category not found.");
    }

    private static void deleteCategory() throws SQLException {

        System.out.print("Enter Category ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean result =
                    categoryRepository.deleteCategory(id);

            System.out.println(result
                    ? "Category deleted successfully!"
                    : "Category not found.");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayCategory(Category category) {

        System.out.println("-----------------------------");
        System.out.println("Category ID: " + category.getCategoryId());
        System.out.println("Category Name: " + category.getCategoryName());
        System.out.println("-----------------------------");
    }

    // ORDER MANAGEMENT

    private static void viewAllOrders() throws SQLException {

        List<Order> orders = orderRepository.getAllOrders();

        System.out.println("\n===== ORDER DETAILS =====");

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for (Order order : orders) {
            displayOrder(order);
        }

        System.out.println("Total Orders: " + orders.size());
    }

    private static void searchOrder() throws SQLException {

        System.out.print("Enter Order ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Order order = orderRepository.getOrderById(id);

        if (order != null) {
            displayOrder(order);
        } else {
            System.out.println("Order not found.");
        }
    }

    private static void addOrder() throws SQLException {

        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Order Date (YYYY-MM-DD): ");
        LocalDate orderDate = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter Order Status (Pending/Shipped/Delivered/Cancelled): ");
        String orderStatus = scanner.nextLine();

        Order order = new Order(
                0,
                customerId,
                orderDate,
                orderStatus
        );

        boolean result = orderRepository.addOrder(order);

        System.out.println(result
                ? "Order added successfully!"
                : "Order could not be added.");
    }

    private static void updateOrderStatus() throws SQLException {

        System.out.print("Enter Order ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Order Status: ");
        String status = scanner.nextLine();

        boolean result = orderRepository.updateOrderStatus(id, status);

        System.out.println(result
                ? "Order status updated successfully!"
                : "Order not found.");
    }

    private static void deleteOrder() throws SQLException {

        System.out.print("Enter Order ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean result = orderRepository.deleteOrder(id);

            System.out.println(result
                    ? "Order deleted successfully!"
                    : "Order not found.");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayOrder(Order order) {

        System.out.println("-----------------------------");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer ID: " + order.getCustomerId());
        System.out.println("Order Date: " + order.getOrderDate());
        System.out.println("Order Status: " + order.getOrderStatus());
        System.out.println("-----------------------------");
    }

    // ORDER ITEM MANAGEMENT

    private static void viewAllOrderItems() throws SQLException {

        List<OrderItem> items =
                orderItemRepository.getAllOrderItems();

        System.out.println("\n===== ORDER ITEM DETAILS =====");

        if (items.isEmpty()) {
            System.out.println("No order items found.");
            return;
        }

        for (OrderItem item : items) {
            displayOrderItem(item);
        }

        System.out.println("Total Order Items: " + items.size());
    }

    private static void searchOrderItem() throws SQLException {

        System.out.print("Enter Order Item ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        OrderItem item =
                orderItemRepository.getOrderItemById(id);

        if (item != null) {
            displayOrderItem(item);
        } else {
            System.out.println("Order item not found.");
        }
    }

    private static void addOrderItem() throws SQLException {

        System.out.print("Enter Order ID: ");
        int orderId = scanner.nextInt();

        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        System.out.print("Enter Unit Price: ");
        BigDecimal unitPrice = scanner.nextBigDecimal();
        scanner.nextLine();

        OrderItem item = new OrderItem(
                0,
                orderId,
                productId,
                quantity,
                unitPrice
        );

        orderItemRepository.addOrderItem(item);
        System.out.println("Order item added successfully!");
    }

    private static void updateOrderItemQuantity() throws SQLException {

        System.out.print("Enter Order Item ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter New Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        orderItemRepository.updateOrderItemQuantity(id, quantity);
        System.out.println("Order item quantity updated successfully!");
    }

    private static void deleteOrderItem() throws SQLException {

        System.out.print("Enter Order Item ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            orderItemRepository.deleteOrderItem(id);
            System.out.println("Order item deleted successfully!");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayOrderItem(OrderItem item) {

        System.out.println("-----------------------------");
        System.out.println("Order Item ID: " + item.getOrderItemId());
        System.out.println("Order ID: " + item.getOrderId());
        System.out.println("Product ID: " + item.getProductId());
        System.out.println("Quantity: " + item.getQuantity());
        System.out.println("Unit Price: " + item.getUnitPrice());
        System.out.println("Item Total: "
                + item.getUnitPrice().multiply(
                        BigDecimal.valueOf(item.getQuantity())
                ));
        System.out.println("-----------------------------");
    }

    // PAYMENT MANAGEMENT

    private static void viewAllPayments() throws SQLException {

        List<Payment> payments =
                paymentRepository.getAllPayments();

        System.out.println("\n===== PAYMENT DETAILS =====");

        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }

        for (Payment payment : payments) {
            displayPayment(payment);
        }

        System.out.println("Total Payments: " + payments.size());
    }

    private static void searchPayment() throws SQLException {

        System.out.print("Enter Payment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Payment payment =
                paymentRepository.getPaymentById(id);

        if (payment != null) {
            displayPayment(payment);
        } else {
            System.out.println("Payment not found.");
        }
    }

    private static void addPayment() throws SQLException {

        System.out.print("Enter Order ID: ");
        int orderId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        LocalDate paymentDate =
                LocalDate.parse(scanner.nextLine());

        System.out.print("Enter Payment Amount: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Enter Payment Method (UPI/Card/Cash): ");
        String paymentMethod = scanner.nextLine();

        System.out.print("Enter Payment Status (Paid/Pending): ");
        String paymentStatus = scanner.nextLine();

        Payment payment = new Payment(
                0,
                orderId,
                paymentDate,
                amount,
                paymentMethod,
                paymentStatus
        );

        paymentRepository.addPayment(payment);

        System.out.println("Payment added successfully!");
    }

    private static void updatePaymentStatus() throws SQLException {

        System.out.print("Enter Payment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Payment Status (Paid/Pending): ");
        String status = scanner.nextLine();

        paymentRepository.updatePaymentStatus(id, status);

        System.out.println("Payment status updated successfully!");
    }

    private static void deletePayment() throws SQLException {

        System.out.print("Enter Payment ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            paymentRepository.deletePayment(id);

            System.out.println("Payment deleted successfully!");

        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayPayment(Payment payment) {

        System.out.println("-----------------------------");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Order ID: " + payment.getOrderId());
        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.println("Amount: " + payment.getAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("Payment Status: " + payment.getPaymentStatus());
        System.out.println("-----------------------------");
    }
}
