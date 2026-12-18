
package com.orders;

import java.math.BigDecimal;
import java.sql.Timestamp;

public record OrderRecord(
        long orderId,
        String customerName,
        String productName,
        int quantity,
        BigDecimal totalAmount,
        String status,
        Timestamp createdAt
) {
}
