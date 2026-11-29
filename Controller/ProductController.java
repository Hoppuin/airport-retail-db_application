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
        view.setProductFilterListener(this::loadProducts);
        view.setProductEditListener(this::openEditDialog);
        view.setAddProductListener(e -> openAddDialog());
        loadProducts();
    }

    private void openAddDialog() {
        AddProductDialog dialog = new AddProductDialog(view, true);

        dialog.getAddButton().addActionListener(e -> {
            String codeText = dialog.getProductCode();
            String name = dialog.getProductName();

            if (codeText.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Product code and name are required.");
                return;
            }

            int code;
            try {
                code = Integer.parseInt(codeText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Product code must be a whole number.");
                return;
            }

            double price;
            try {
                price = Double.parseDouble(dialog.getPriceText());
                if (price < 0) 
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid price (e.g. 25.50).");
                return;
            }

            Product p = new Product(code, name, dialog.getCategory(),
                                    dialog.getDescriptionText(), price, false);
            sql.add(p);
            loadProducts();
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    private void openEditDialog(int row) {
        // Row layout: code, name, category, description, price, status
        Object[] r = view.getProductRow(row);

        AddProductDialog dialog = new AddProductDialog(view, true);
        dialog.setEditMode(
            String.valueOf(r[0]), String.valueOf(r[1]), String.valueOf(r[2]),
            String.valueOf(r[4]), String.valueOf(r[3]));

        dialog.getAddButton().addActionListener(e -> {
            String name = dialog.getProductName();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Name is required.");
                return;
            }

            double price;
            try {
                price = Double.parseDouble(dialog.getPriceText());
                if (price < 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid price (e.g. 25.50).");
                return;
            }

            int code = Integer.parseInt(String.valueOf(r[0]));
            boolean discontinued = "Discontinued".equals(String.valueOf(r[5]));

            Product p = new Product(code, name, dialog.getCategory(), dialog.getDescriptionText(), price, discontinued);
            sql.update(p);  
            loadProducts();
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    private void loadProducts() {
        List<Object[]> rows = new ArrayList<>();
        List<Product> products = sql.getByFilter(

        view.getProductSearchText(),
        view.getProductCategoryFilter(),
        view.getProductStatusFilter());

        for (Product product : products) {
            rows.add(new Object[]{
                product.getProductCode(),
                product.getName(),
                product.getCategory(),
                product.getDescription(),
                String.format("%.2f", product.getPrice()),
                product.isDiscontinued() ? "Discontinued" : "Active",
                null
            });
        }
        view.setProductRows(rows);
    }
}