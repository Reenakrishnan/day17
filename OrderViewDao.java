
package com.orders;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderViewDao {

    public List<OrderRecord> getOrderSummary() throws SQLException {

        List<OrderRecord> orders = new ArrayList<>();

        String sql = "SELECT * FROM vw_order_summary";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OrderRecord order = new OrderRecord(
                        rs.getLong("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                );

                orders.add(order);
            }
        }

        return orders;
    }
}
