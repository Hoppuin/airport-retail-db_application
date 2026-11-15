package Model.product;

import Model.Database;
import java.sql.*;

// https://docs.oracle.com/javase/8/docs/api/java/sql/PreparedStatement.html -> I used this for execute statements in the object to SQL

public class ProductSQL {

    public void add(Product product) {
        String sql =    "INSERT INTO product (product_name, product_category, description, unit_price)" + 
                        "VALUES (?, ?, ?, ?)";

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(sql)) {

            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getCategory());
            pstmt.setString(3, product.getDescription());
            pstmt.setDouble(4, product.getPrice());
            pstmt.executeUpdate();

            System.out.println("Product added!");
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}