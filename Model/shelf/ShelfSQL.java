package Model.shelf;

import Model.Database;

import java.sql.*;
import java.util.*;

// https://docs.oracle.com/javase/8/docs/api/java/sql/PreparedStatement.html -> I used this for execute statements in the object to SQL

public class ShelfSQL {

    // Shelf
    public boolean add(Shelf shelf) {
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO shelf (product_code, aisle_no, position, quantity_on_shelf, capacity, status, last_restocked_date) ");
        query.append("VALUES (?, ?, ?, ?, ?, ?, ?) ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, shelf.getProductCode());
            pstmt.setString(2, shelf.getAisleNo());
            pstmt.setString(3, shelf.getPosition());
            pstmt.setInt(4, shelf.getQuantityOnShelf());
            pstmt.setInt(5, shelf.getCapacity());
            pstmt.setString(6, shelf.getStatus().getLabel());
            pstmt.setDate(7, shelf.getLastRestockedDate());
            pstmt.executeUpdate();

            System.out.println("Shelf added!");
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {     // product code does not exist
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public boolean delete(int shelfId) {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM shelf ");
        query.append("WHERE shelf_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, shelfId);
            pstmt.executeUpdate();
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {     // shelf is still used by inventory records
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public boolean update(Shelf shelf) {       // for edit
        StringBuilder query = new StringBuilder();
        query.append("UPDATE shelf SET product_code = ?, aisle_no = ?, position = ?, quantity_on_shelf = ?, capacity = ?, status = ?, last_restocked_date = ? ");
        query.append("WHERE shelf_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, shelf.getProductCode());
            pstmt.setString(2, shelf.getAisleNo());
            pstmt.setString(3, shelf.getPosition());
            pstmt.setInt(4, shelf.getQuantityOnShelf());
            pstmt.setInt(5, shelf.getCapacity());
            pstmt.setString(6, shelf.getStatus().getLabel());
            pstmt.setDate(7, shelf.getLastRestockedDate());
            pstmt.setInt(8, shelf.getShelfId());
            pstmt.executeUpdate();

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public List<Shelf> getByFilter(String searchText, String location, String status) {
        List<Shelf> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT * ");
        query.append("FROM shelf ");
        query.append("WHERE (shelf_id LIKE ? OR product_code LIKE ?) ");
        query.append("AND (? = 'All' OR CONCAT(aisle_no, '-', position) = ?) ");
        query.append("AND (? = 'All' OR status = ?) ");
        query.append("ORDER BY shelf_id ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            String like = "%" + searchText + "%";

            pstmt.setString(1, like);
            pstmt.setString(2, like);
            pstmt.setString(3, location);
            pstmt.setString(4, location);
            pstmt.setString(5, status);
            pstmt.setString(6, status);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new Shelf(
                    rs.getInt("shelf_id"),
                    rs.getInt("product_code"),
                    rs.getString("aisle_no"),
                    rs.getString("position"),
                    rs.getInt("quantity_on_shelf"),
                    rs.getInt("capacity"),
                    ShelfStatus.fromLabel(rs.getString("status")),
                    rs.getDate("last_restocked_date")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }



    // ShelfReport
    public List<ShelfReport> getStockingReport(int month, int year) {
        List<ShelfReport> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT s.aisle_no, s.position, s.capacity, p.product_name, p.product_category, s.quantity_on_shelf ");
        query.append("FROM shelf s ");
        query.append("JOIN product p ON s.product_code = p.product_code ");
        query.append("WHERE MONTH(s.last_restocked_date) = ? ");
        query.append("AND YEAR(s.last_restocked_date) = ? ");
        query.append("ORDER BY s.aisle_no, s.position ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, month);
            pstmt.setInt(2, year);
            
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new ShelfReport(
                    rs.getString("aisle_no"),
                    rs.getString("position"),
                    rs.getInt("capacity"),
                    rs.getString("product_name"),
                    rs.getString("product_category"),
                    rs.getInt("quantity_on_shelf")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

}