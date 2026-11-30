package Controller;

import View.MainView;

public class MainController {
    public MainController(MainView view) {
        new ProductController(view);
        new ShelfController(view);
        // new InventoryController(view);
        // new ShelfController(view);
        new InventoryController(view);
        // new SupplierController(view);
    }
}