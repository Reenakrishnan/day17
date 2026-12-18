
package com.orders;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConcurrencyDemo {

    public void runConcurrentOrders() {

        OrderService service = new OrderService();

        // First 10 tasks using a fixed thread pool
        ExecutorService fixedExecutor =
                Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 10; i++) {

            fixedExecutor.submit(() -> {
                try {
                    service.placeOrder(5, 1);
                } catch (Exception e) {
                    System.out.println("Order failed: " + e.getMessage());
                }
            });
        }

        fixedExecutor.shutdown();

        // Next 10 tasks using virtual threads
        try (ExecutorService virtualExecutor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 10; i++) {

                virtualExecutor.submit(() -> {
                    try {
                        service.placeOrder(5, 1);
                    } catch (Exception e) {
                        System.out.println("Order failed: " + e.getMessage());
                    }
                });
            }
        }
    }
}
