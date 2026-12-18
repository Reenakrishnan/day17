
package com.orders;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class OrderService {

    public void placeOrder(int productId, int quantity)
            throws SQLException {

        String sql = "{CALL sp_place_order(?, ?, ?, ?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, productId);
            cs.setInt(2, quantity);

            cs.registerOutParameter(3, Types.BIGINT);
            cs.registerOutParameter(4, Types.VARCHAR);

            cs.execute();

            long orderId = cs.getLong(3);
            String status = cs.getString(4);

            System.out.println("Order ID: " + orderId);
            System.out.println("Order Status: " + status);
        }
    }
}
