
package com.orders;

import java.math.BigDecimal;

public record Order(
        long orderId,
        String customerName,
        int productId,
        int quantity,
        BigDecimal totalAmount,
        String status
) {
}
