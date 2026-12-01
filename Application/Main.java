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
    }
}
