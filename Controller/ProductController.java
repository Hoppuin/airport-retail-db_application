package Controller;

import Model.product.Product;
import Model.product.ProductSQL;
import View.AddProductDialog;
import View.MainView;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductController {
    private final MainView view;
    private final ProductSQL sql = new ProductSQL();

    public ProductController(MainView view) {
        this.view = view;
        view.setAddProductListener(e -> openAddDialog());
        view.setDeleteProductListener(this::deleteProduct);
        view.setEditProductListener(this::openEditDialog);
        view.setFilterProductListener(this::loadProducts);
        loadProducts();
    }



    // Add
    private void openAddDialog() {
        AddProductDialog dialog = new AddProductDialog(view, true);

        dialog.getAddButton().addActionListener(e -> {
            String name = dialog.getProductName();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Product name is required.");
                return;
            }

            double price;
            try {
                price = Double.parseDouble(dialog.getUnitPriceString());
                if (price < 0) 
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid price (e.g. 25.50).");
                return;
            }

            Product product = new Product(0, name, dialog.getProductCategory(),
                                    dialog.getDescriptionText(), price,
                                    "Discontinued".equals(dialog.getProductStatus()));

            // for duplicates
            if (!sql.add(product)) {
                JOptionPane.showMessageDialog(dialog, "Could not add product. The name already exist.");
                return;
            }

            loadProducts();
            JOptionPane.showMessageDialog(dialog, "Product added successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }


    // Delete
    private void deleteProduct(int row) {
        Object[] rowData = view.getProductRow(row);
        int code = Integer.parseInt(String.valueOf(rowData[0]));
        String name = String.valueOf(rowData[1]);

        int choice = JOptionPane.showConfirmDialog(view,
                "Delete \"" + name + "\" (code " + code + ")?\nThis cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            sql.delete(code);
            loadProducts();
            JOptionPane.showMessageDialog(view, "Product deleted successfully.");
        }
    }



    // Edit
    private void openEditDialog(int row) {
        Object[] rowData = view.getProductRow(row);

        AddProductDialog dialog = new AddProductDialog(view, true);
        dialog.setEditMode(
            String.valueOf(rowData[0]), String.valueOf(rowData[1]), String.valueOf(rowData[2]),
            String.valueOf(rowData[4]), String.valueOf(rowData[3]),
            String.valueOf(rowData[5]));

        dialog.getAddButton().addActionListener(e -> {
            String name = dialog.getProductName();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Name is required.");
                return;
            }

            double price;
            try {
                price = Double.parseDouble(dialog.getUnitPriceString());
                if (price < 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid price (e.g. 25.50).");
                return;
            }

            int code = Integer.parseInt(String.valueOf(rowData[0]));
            boolean discontinued = "Discontinued".equals(dialog.getProductStatus());

            Product product = new Product(code, name, dialog.getProductCategory(), dialog.getDescriptionText(), price, discontinued);
            
            // for duplicates
            if (!sql.update(product)) {
                JOptionPane.showMessageDialog(dialog, "Could not update product. The name may already exist.");
                return;
            }

            loadProducts();
            JOptionPane.showMessageDialog(dialog, "Product changed successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }



    // Load / Filter
    private void loadProducts() {
        List<Object[]> rowData = new ArrayList<>();
        List<Product> products = sql.getByFilter(

        view.getProductSearchText(),
        view.getProductCategoryFilter(),
        view.getProductStatusFilter());

        for (Product product : products) {
            rowData.add(new Object[]{
                product.getProductCode(),
                product.getProductName(),
                product.getProductCategory(),
                product.getDescription(),
                String.format("%.2f", product.getUnitPrice()),
                product.isDiscontinued() ? "Discontinued" : "Active",
                null,
                null
            });
        }
        view.setProductRowData(rowData);
    }
}



// FOR GROUPMATES: make your own controller with:
// constructor: connect the view listeners nasa mainView, then call load method once
// openAddDialog(), openEditDialog(int row), delete method(int row)
// load method that gets the filtered list and fills the table with setXxxRowData() naming convention
// Validate input (empty fields, numbers) before calling the SQL class.
// Use "ex" for NumberFormatException because "e" is already the button event.