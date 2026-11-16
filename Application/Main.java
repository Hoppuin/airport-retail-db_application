/*
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
*/
package Application;

// Import Models Here
import Model.Database;
import Model.product.Product;
import Model.product.ProductSQL;

// Import Views Here
import View.ProductView;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        Database.connectDB();
        new ProductView().setVisible(true);
        // testingm
        // Product p = new Product(0, "Test Item", "Snacks", "Test description", 99.50, false);
        // new ProductSQL().add(p);
    }
}
