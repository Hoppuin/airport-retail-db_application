package Model.product;

import Model.Database;
import java.sql.*;
import java.util.*; // specifically List

// https://docs.oracle.com/javase/8/docs/api/java/sql/PreparedStatement.html -> I used this for execute statements in the object to SQL

public class ProductSQL {

    public void add(Product product) {
        StringBuilder query = new StringBuilder();
        query.append("  INSERT INTO product (product_name, product_category, description, unit_price) "); 
        query.append("  VALUES (?, ?, ?, ?)");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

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

    public void delete(int productCode) {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM product ");
        query.append("WHERE product_code = ? ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, productCode);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void update(Product product) {       // for edit
        StringBuilder query = new StringBuilder();
        query.append("UPDATE product SET product_name = ?, product_category = ?, description = ?, unit_price = ?, discontinued = ? ");
        query.append("WHERE product_code = ? ");
        
        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getCategory());
            pstmt.setString(3, product.getDescription());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setBoolean(5, product.isDiscontinued());
            pstmt.setInt(6, product.getProductCode());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT * ");
        query.append("FROM product ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new Product(
                    rs.getInt("product_code"), 
                    rs.getString("product_name"), 
                    rs.getString("product_category"), 
                    rs.getString("description"), 
                    rs.getDouble("unit_price"), 
                    rs.getBoolean("discontinued")));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return list;
    }

    public List<Product> getByFilter(String text, String category, String status) {
        List<Product> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT * ");
        query.append("FROM product ");
        query.append("WHERE (product_name LIKE ? OR product_code LIKE ?) ");
        query.append("AND (? = 'All' OR product_category = ?) ");
        query.append("AND (? = 'All' OR discontinued = ?) ");
        query.append("ORDER BY product_code ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            String like = "%" + text + "%";
            boolean discontinued = status.equals("Discontinued");

            pstmt.setString(1, like);
            pstmt.setString(2, like);
            pstmt.setString(3, category);
            pstmt.setString(4, category);
            pstmt.setString(5, status);
            pstmt.setBoolean(6, discontinued);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new Product(
                    rs.getInt("product_code"), 
                    rs.getString("product_name"), 
                    rs.getString("product_category"), 
                    rs.getString("description"), 
                    rs.getDouble("unit_price"), 
                    rs.getBoolean("discontinued")));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return list;
    }

}