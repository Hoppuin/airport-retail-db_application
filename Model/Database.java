/*
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
*/
package Model;

import java.sql.*;

public class Database {
    private static final String DB_URL = "jdbc:mysql://localhost:3310/airport_retail_management_database";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    private static Connection conn = null;

    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        connectDB();
    }

    public static void connectDB() {
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            System.out.println("Connected to Airport Retail DB Application");
        } catch (SQLException ex) {
            System.getLogger(Database.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                connectDB();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return conn;
    }

}
