package Model.supplier;

import java.util.ArrayList;
import java.util.List;
import Model.Database;
import java.sql.*;

// https://docs.oracle.com/javase/8/docs/api/java/sql/PreparedStatement.html -> I used this for execute statements in the object to SQL

public class SupplierSQL 
{

    public boolean add(Supplier supplier) 
    {
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO supplier ");
        query.append("(supplier_name, contact_number, email, address, status) ");
        query.append("VALUES (?, ?, ?, ?, ?) ");

        Connection c = Database.getConnection();
        if (c == null) 
        {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) 
        {

            pstmt.setString(1, supplier.getSupplierName());
            pstmt.setString(2, supplier.getContactNumber());
            pstmt.setString(3, supplier.getEmail());
            pstmt.setString(4, supplier.getAddress());
            pstmt.setString(5, supplier.getStatus().name());

            pstmt.executeUpdate();

            System.out.println("Supplier added!");
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public void delete(int supplierId) 
    {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM supplier ");
        query.append("WHERE supplier_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) 
        {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) 
        {

            pstmt.setInt(1, supplierId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public boolean update(Supplier supplier) 
    {
        StringBuilder query = new StringBuilder();
<<<<<<< HEAD
        query.append("UPDATE supplierSET ");
=======
        query.append("UPDATE supplier SET ");
>>>>>>> e1e0db93914aaa74516b0a6b9628027beeea22d3
        query.append("supplier_name = ?, contact_number = ?, ");
        query.append("email = ?, address = ?, status = ? ");
        query.append("WHERE supplier_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) 
        {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) 
        {

            pstmt.setString(1, supplier.getSupplierName());
            pstmt.setString(2, supplier.getContactNumber());
            pstmt.setString(3, supplier.getEmail());
            pstmt.setString(4, supplier.getAddress());
            pstmt.setString(5, supplier.getStatus().name());
            pstmt.setInt(6, supplier.getSupplierId());

            pstmt.executeUpdate();

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Supplier> getByFilter(String supplierName, String address, SupplierStatus status) 
    {
        List<Supplier> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT * ");
        query.append("FROM supplier ");
        query.append("WHERE (supplier_name LIKE ? OR supplier_id LIKE ?) ");
        query.append("AND (? = 'All' OR address LIKE ?) ");
        query.append("AND (? = 'All' OR status = ?) ");
        query.append("ORDER BY supplier_id ");

        Connection c = Database.getConnection();
        if (c == null) 
        {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) 
        {

            String like = "%" + supplierName + "%";
            String addressLike = "%" + address + "%";

            pstmt.setString(1, like);
            pstmt.setString(2, like);
            pstmt.setString(3, address == null || address.isEmpty() ? "All" : address);
            pstmt.setString(4, addressLike);
            pstmt.setString(5, status == null ? "All" : status.name());
            pstmt.setString(6, status == null ? "All" : status.name());

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) 
            {
                list.add(new Supplier(
                    rs.getInt("supplier_id"),
                    rs.getString("supplier_name"),
                    rs.getString("contact_number"),
                    rs.getString("email"),
                    rs.getString("address"),
                    SupplierStatus.valueOf(rs.getString("status"))
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
