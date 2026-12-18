
package com.orders;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    // CREATE - Insert a new order
    public void createOrder(Order order) throws SQLException {

        String sql = "INSERT INTO orders " +
                "(customer_name, product_id, quantity, total_amount, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, order.customerName());
            ps.setInt(2, order.productId());
            ps.setInt(3, order.quantity());
            ps.setBigDecimal(4, order.totalAmount());
            ps.setString(5, order.status());

            ps.executeUpdate();
        }
    }

    // READ - Find order by ID
    public Order findById(long orderId) throws SQLException {

        String sql = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Order(
                            rs.getLong("order_id"),
                            rs.getString("customer_name"),
                            rs.getInt("product_id"),
                            rs.getInt("quantity"),
                            rs.getBigDecimal("total_amount"),
                            rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    // UPDATE - Update order status
    public void updateStatus(long orderId, String status)
            throws SQLException {

        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setLong(2, orderId);

            ps.executeUpdate();
        }
    }

    // DELETE - Delete an order
    public void deleteOrder(long orderId) throws SQLException {

        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            ps.executeUpdate();
        }
    }

    // LIST - Display all orders
    public List<Order> listOrders() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(new Order(
                        rs.getLong("order_id"),
                        rs.getString("customer_name"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("status")
                ));
            }
        }

        return orders;
    }
}
