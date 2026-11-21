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
import View.MainView;
import View.AddInventoryDialog;
import View.AddProductDialog;
import View.AddShelfDialog;
import View.AddSupplierDialog;

// Import Controllers Here
import Controller.MainController;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        Database.connectDB();
        com.formdev.flatlaf.FlatLightLaf.setup();
        
        MainView view = new MainView();
        new MainController(view);
        view.setVisible(true);
        /* try dialog windows eto yung for the adding of data

        new AddProductDialog(null, true).setVisible(true);
        new AddShelfDialog(null, true).setVisible(true);
        new AddInventoryDialog(null, true).setVisible(true);
        new AddSupplierDialog(null, true).setVisible(true);
        */


        // testingm
        // Product p = new Product(0, "Test Item", "Snacks", "Test description", 99.50, false);
        // new ProductSQL().add(p);
    }
}
