package Model.inventory;

import Model.Database;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InventorySQL {

    public boolean add(Inventory inventory) {
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO inventory (product_code, supplier_id, shelf_id, quantity, inventory_location, expiration_date, restock_date) ");
        query.append("VALUES (?, ?, ?, ?, ?, ?, ?) ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, inventory.getProductCode());
            pstmt.setInt(2, inventory.getSupplierId());
            pstmt.setInt(3, inventory.getShelfId());
            pstmt.setInt(4, inventory.getQuantity());
            pstmt.setString(5, inventory.getInventoryLocation());

            if (inventory.getExpirationDate() != null) {
                pstmt.setDate(6, Date.valueOf(inventory.getExpirationDate()));
            } else {
                pstmt.setNull(6, Types.DATE);
            }

            pstmt.setDate(7, Date.valueOf(inventory.getRestockDate()));
            pstmt.executeUpdate();

            System.out.println("Inventory added!");
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void delete(int inventoryId) {
        StringBuilder query = new StringBuilder();
        query.append("DELETE FROM inventory ");
        query.append("WHERE inventory_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, inventoryId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean update(Inventory inventory) {
        StringBuilder query = new StringBuilder();
        query.append("UPDATE inventory SET product_code = ?, supplier_id = ?, shelf_id = ?, quantity = ?, ");
        query.append("inventory_location = ?, expiration_date = ?, restock_date = ? ");
        query.append("WHERE inventory_id = ? ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return false;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setInt(1, inventory.getProductCode());
            pstmt.setInt(2, inventory.getSupplierId());
            pstmt.setInt(3, inventory.getShelfId());
            pstmt.setInt(4, inventory.getQuantity());
            pstmt.setString(5, inventory.getInventoryLocation());

            if (inventory.getExpirationDate() != null) {
                pstmt.setDate(6, Date.valueOf(inventory.getExpirationDate()));
            } else {
                pstmt.setNull(6, Types.DATE);
            }

            pstmt.setDate(7, Date.valueOf(inventory.getRestockDate()));
            pstmt.setInt(8, inventory.getInventoryId());
            pstmt.executeUpdate();

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Inventory> getByFilter(String searchText, String inventoryLocation, String restockMonth) {
        List<Inventory> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT * ");
        query.append("FROM inventory ");
        query.append("WHERE (inventory_id LIKE ? OR product_code LIKE ? OR supplier_id LIKE ? OR shelf_id LIKE ? OR restock_date LIKE ?) ");
        query.append("AND (? = 'All' OR inventory_location = ?) ");
        query.append("AND (? = 'All' OR MONTH(restock_date) = ?) ");
        query.append("ORDER BY inventory_id ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            String like = "%" + searchText + "%";
            int monthNum = getMonthNumber(restockMonth);

            pstmt.setString(1, like);
            pstmt.setString(2, like);
            pstmt.setString(3, like);
            pstmt.setString(4, like);
            pstmt.setString(5, like);
            pstmt.setString(6, inventoryLocation);
            pstmt.setString(7, inventoryLocation);
            pstmt.setString(8, restockMonth);
            pstmt.setInt(9, monthNum);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Date expSql = rs.getDate("expiration_date");
                Date restockSql = rs.getDate("restock_date");

                LocalDate expirationDate = (expSql != null) ? expSql.toLocalDate() : null;
                LocalDate restockDate = (restockSql != null) ? restockSql.toLocalDate() : null;

                list.add(new Inventory(
                    rs.getInt("inventory_id"),
                    rs.getInt("product_code"),
                    rs.getInt("supplier_id"),
                    rs.getInt("shelf_id"),
                    rs.getInt("quantity"),
                    rs.getString("inventory_location"),
                    expirationDate,
                    restockDate
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    private int getMonthNumber(String monthName) {
        if (monthName == null) return 0;
        switch (monthName) {
            case "January":   return 1;
            case "February":  return 2;
            case "March":     return 3;
            case "April":     return 4;
            case "May":       return 5;
            case "June":      return 6;
            case "July":      return 7;
            case "August":    return 8;
            case "September": return 9;
            case "October":   return 10;
            case "November":  return 11;
            case "December":  return 12;
            default:          return 0;
        }
    }

    public List<Object[]> getDiscontinuedProductReport(int month, int year) {
        List<Object[]> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT p.product_code, p.product_name, SUM(i.quantity) AS qty_remaining, i.inventory_location ");
        query.append("FROM product p ");
        query.append("JOIN inventory i ON p.product_code = i.product_code ");
        query.append("WHERE p.discontinued = 1 ");
        query.append("AND MONTH(i.restock_date) = ? ");
        query.append("AND YEAR(i.restock_date) = ? ");
        query.append("GROUP BY p.product_code, p.product_name, i.inventory_location ");
        query.append("ORDER BY p.product_code, i.inventory_location ");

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
                list.add(new Object[]{
                    rs.getInt("product_code"),
                    rs.getString("product_name"),
                    rs.getInt("qty_remaining"),
                    rs.getString("inventory_location")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Object[]> getInventoryStatusReport(int month, int year) {
        List<Object[]> list = new ArrayList<>();
        StringBuilder query = new StringBuilder();

        query.append("SELECT p.product_code, p.product_name, p.product_category, ");
        query.append("SUM(i.quantity) AS qty_in_stock, i.inventory_location, ");
        query.append("(SUM(i.quantity) - (s.capacity - s.quantity_on_shelf)) AS remaining_stock, ");
        query.append("MAX(i.restock_date) AS last_restocked ");
        query.append("FROM inventory i ");
        query.append("JOIN product p ON i.product_code = p.product_code ");
        query.append("JOIN shelf s ON i.shelf_id = s.shelf_id ");
        query.append("WHERE MONTH(i.restock_date) = ? ");
        query.append("AND YEAR(i.restock_date) = ? ");
        query.append("GROUP BY p.product_code, p.product_name, p.product_category, ");
        query.append("i.inventory_location, s.shelf_id, s.capacity, s.quantity_on_shelf ");
        query.append("ORDER BY p.product_code, i.inventory_location ");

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
                Date restockSql = rs.getDate("last_restocked");
                String lastRestocked = (restockSql != null) ? restockSql.toLocalDate().toString() : "";

                list.add(new Object[]{
                    rs.getInt("product_code"),
                    rs.getString("product_name"),
                    rs.getString("product_category"),
                    rs.getInt("qty_in_stock"),
                    rs.getString("inventory_location"),
                    rs.getInt("remaining_stock"),
                    lastRestocked
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Object[]> getExpiringProductReport(int month, int year) {
        List<Object[]> list = new ArrayList<>();

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.plusDays(30);

        StringBuilder query = new StringBuilder();
        query.append("SELECT p.product_code, p.product_name, i.quantity, ");
        query.append("i.inventory_location, CONCAT(s.aisle_no, '-', s.position) AS shelf_location, i.expiration_date ");
        query.append("FROM inventory i ");
        query.append("JOIN product p ON i.product_code = p.product_code ");
        query.append("JOIN shelf s ON i.shelf_id = s.shelf_id ");
        query.append("WHERE i.expiration_date IS NOT NULL ");
        query.append("AND i.expiration_date BETWEEN ? AND ? ");
        query.append("ORDER BY i.expiration_date, p.product_code ");

        Connection c = Database.getConnection();
        if (c == null) {
            System.out.println("No database connection.");
            return list;
        }

        try (PreparedStatement pstmt = c.prepareStatement(query.toString())) {

            pstmt.setDate(1, Date.valueOf(start));
            pstmt.setDate(2, Date.valueOf(end));

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("product_code"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getString("inventory_location"),
                    rs.getString("shelf_location"),
                    rs.getDate("expiration_date").toLocalDate().toString()
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
