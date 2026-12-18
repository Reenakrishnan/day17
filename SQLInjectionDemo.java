
package com.orders;

import java.sql.*;

public class SQLInjectionDemo {

    public void demonstrate() throws SQLException {

        String input = "' OR '1'='1";

        // Unsafe method using Statement
        System.out.println("Using Statement:");

        String unsafeSql =
                "SELECT * FROM products WHERE product_name = '" + input + "'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(unsafeSql)) {

            while (rs.next()) {
                System.out.println(rs.getString("product_name"));
            }
        }

        // Safe method using PreparedStatement
        System.out.println("\nUsing PreparedStatement:");

        String safeSql =
                "SELECT * FROM products WHERE product_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(safeSql)) {

            ps.setString(1, input);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("No matching product found.");
                } else {
                    do {
                        System.out.println(rs.getString("product_name"));
                    } while (rs.next());
                }
            }
        }
    }
}
