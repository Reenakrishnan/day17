
package com.orders;

import java.math.BigDecimal;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try {
            // 1. Order DAO operations
            OrderDao dao = new OrderDao();

            Order order = new Order(
                    0,
                    "Bhavya",
                    1,
                    1,
                    new BigDecimal("50000.00"),
                    "PENDING"
            );

            dao.createOrder(order);
            System.out.println("Order created successfully!");

            // 2. Find order
            Order found = dao.findById(1);

            if (found != null) {
                System.out.println("Found Order: " + found);
            }

            // 3. Update order status
            dao.updateStatus(1, "CONFIRMED");
            System.out.println("Order status updated!");

            // 4. List orders
            System.out.println("All Orders:");
            for (Order o : dao.listOrders()) {
                System.out.println(o);
            }

            // 5. Stored procedure demonstration
            OrderService service = new OrderService();

            System.out.println("\nValid Order:");
            service.placeOrder(1, 2);

            System.out.println("\nInsufficient Stock Test:");
            service.placeOrder(1, 100);

            // 6. SQL Injection demonstration
            System.out.println("\nSQL Injection Test:");
            SQLInjectionDemo injection = new SQLInjectionDemo();
            injection.demonstrate();

            // 7. Read order summary view
            System.out.println("\nOrder Summary:");
            OrderViewDao viewDao = new OrderViewDao();

            for (OrderRecord record : viewDao.getOrderSummary()) {
                System.out.println(record);
            }

            // 8. Delete an order
            dao.deleteOrder(1);
            System.out.println("\nOrder deleted!");

            // 9. Concurrent order processing
            System.out.println("\nConcurrent Order Processing:");
            ConcurrencyDemo concurrency = new ConcurrencyDemo();
            concurrency.runConcurrentOrders();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
