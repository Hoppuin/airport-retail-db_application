/*
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
*/
package Application;

// Import Model
import Model.Database;

// Import View
import View.MainView;
import View.ReportDialogDiscontinuedProduct;
import View.ReportDialogInventoryStatus;
import View.ReportDialogProductExpiration;
// Import Controllers
import Controller.MainController;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing DB Connection...");
        Database.connectDB();
        com.formdev.flatlaf.FlatLightLaf.setup();
        
        MainView view = new MainView();
        new MainController(view);
        view.setVisible(true);
        new ReportDialogDiscontinuedProduct(null, true).setVisible(true);
        new ReportDialogInventoryStatus(null, true).setVisible(true);
        new ReportDialogProductExpiration(null, true).setVisible(true);

        /* try dialog windows eto yung for the adding of data

        
        new AddShelfDialog(null, true).setVisible(true);
        new AddInventoryDialog(null, true).setVisible(true);
        new AddSupplierDialog(null, true).setVisible(true);
        */


        // testingm
        // Product p = new Product(0, "Test Item", "Snacks", "Test description", 99.50, false);
        // new ProductSQL().add(p);
    }
}
