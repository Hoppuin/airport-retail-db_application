package Controller;

import Model.inventory.Inventory;
import Model.inventory.InventorySQL;
import Model.product.Product;
import Model.product.ProductSQL;
import Model.shelf.Shelf;
import Model.shelf.ShelfSQL;
import Model.supplier.Supplier;
import Model.supplier.SupplierSQL;
import View.AddInventoryDialog;
import View.MainView;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import View.ReportDialogDiscontinuedProduct;
import View.ReportDialogProductExpiration;
import View.ReportDialogInventoryStatus;

public class InventoryController {
    private final MainView view;
    private final InventorySQL sql = new InventorySQL();
    private final ProductSQL productSql = new ProductSQL();
    private final SupplierSQL supplierSql = new SupplierSQL();
    private final ShelfSQL shelfSql = new ShelfSQL();

    public InventoryController(MainView view) {
        this.view = view;
        view.setAddInventoryListener(e -> openAddDialog());
        view.setDeleteInventoryListener(this::deleteInventory);
        view.setEditInventoryListener(this::openEditDialog);
        view.setFilterInventoryListener(this::loadInventory);
        view.setGenerateDiscontinuedReportListener(e -> openDiscontinuedReportDialog());
        view.setGenerateProductExpirationReportListener(e -> openExpirationReportDialog());
        view.setGenerateInventoryStatusReportListener(e -> openInventoryStatusReportDialog());
        loadInventory();
    }

    // Fill the Product Code, Supplier ID and Shelf ID dropdowns
    private void loadDialogOptions(AddInventoryDialog dialog) {
        List<String> productCodes = new ArrayList<>();
        for (Product p : productSql.getByFilter("", "All", "All")) {
            productCodes.add(String.valueOf(p.getProductCode()));
        }

        List<String> supplierIds = new ArrayList<>();
        for (Supplier s : supplierSql.getByFilter("", "All", null)) {
            supplierIds.add(String.valueOf(s.getSupplierId()));
        }

        List<String> shelfIds = new ArrayList<>();
        for (Shelf sh : shelfSql.getByFilter("", "All", "All")) {
            shelfIds.add(String.valueOf(sh.getShelfId()));
        }

        dialog.setProductCodes(productCodes);
        dialog.setSupplierIds(supplierIds);
        dialog.setShelfIds(shelfIds);
    }

    // Add
    private void openAddDialog() {
        AddInventoryDialog dialog = new AddInventoryDialog(view, true);
        loadDialogOptions(dialog);
        dialog.getCancelButton().addActionListener(e -> dialog.dispose());

        dialog.getAddButton().addActionListener(e -> {
            Inventory inventory = validateAndBuildInventory(dialog, 0);
            if (inventory == null) {
                return;
            }

            if (!sql.add(inventory)) {
                JOptionPane.showMessageDialog(dialog,
                        "Could not add inventory. Make sure Product Code and Supplier ID exist.");
                return;
            }

            loadInventory();
            JOptionPane.showMessageDialog(view, "Inventory added successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    // Delete
    private void deleteInventory(int row) {
        Object[] rowData = view.getInventoryRow(row);
        int id = Integer.parseInt(String.valueOf(rowData[0]));
        String productCode = String.valueOf(rowData[1]);

        int choice = JOptionPane.showConfirmDialog(view,
                "Delete Inventory ID " + id + " (Product Code " + productCode + ")?\nThis cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            sql.delete(id);
            loadInventory();
            JOptionPane.showMessageDialog(view, "Inventory deleted successfully.");
        }
    }

    // Edit
    private void openEditDialog(int row) {
        Object[] rowData = view.getInventoryRow(row);

        AddInventoryDialog dialog = new AddInventoryDialog(view, true);
        loadDialogOptions(dialog);
        dialog.getCancelButton().addActionListener(e -> dialog.dispose());

        String expText = "N/A".equals(String.valueOf(rowData[6])) ? "" : String.valueOf(rowData[6]);

        dialog.setEditMode(
            String.valueOf(rowData[0]), // Inventory ID
            String.valueOf(rowData[1]), // Product Code
            String.valueOf(rowData[2]), // Supplier ID
            String.valueOf(rowData[3]), // Shelf ID
            String.valueOf(rowData[4]), // Quantity
            String.valueOf(rowData[5]), // Location (column 5 in tbl_inventory)
            expText,                    // Expiration Date (column 6)
            String.valueOf(rowData[7])  // Restock Date (column 7)
        );

        dialog.getAddButton().addActionListener(e -> {
            int id = Integer.parseInt(String.valueOf(rowData[0]));
            Inventory inventory = validateAndBuildInventory(dialog, id);
            if (inventory == null) {
                return;
            }

            if (!sql.update(inventory)) {
                JOptionPane.showMessageDialog(dialog,
                        "Could not update inventory. Make sure Product Code and Supplier ID exist.");
                return;
            }

            loadInventory();
            JOptionPane.showMessageDialog(view, "Inventory changed successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    // Load / Filter
    private void loadInventory() {
        List<Object[]> rowData = new ArrayList<>();
        List<Inventory> records = sql.getByFilter(
            view.getInventorySearchText(),
            view.getInventoryLocationFilter(),
            view.getInventoryRestockMonthFilter()
        );

        for (Inventory inv : records) {
            rowData.add(new Object[]{
                inv.getInventoryId(),                                                       // col 0: Inventory ID
                inv.getProductCode(),                                                       // col 1: Product Code
                inv.getSupplierId(),                                                        // col 2: Supplier ID
                inv.getShelfId(),                                                           // col 3: Shelf ID
                inv.getQuantity(),                                                          // col 4: Quantity
                inv.getInventoryLocation(),                                                 // col 5: Location
                inv.getExpirationDate() != null ? inv.getExpirationDate().toString() : "N/A", // col 6: Expiration Date
                inv.getRestockDate() != null ? inv.getRestockDate().toString() : "",        // col 7: Restock Date
                null,                                                                       // col 8: Edit button
                null                                                                        // col 9: Delete button
            });
        }
        view.setInventoryRowData(rowData);
    }

    // Input validation for Add and Edit
    private Inventory validateAndBuildInventory(AddInventoryDialog dialog, int inventoryId) {
        int productCode;
        try {
            productCode = Integer.parseInt(dialog.getProductCodeString());
            if (productCode <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid Product Code (e.g. 1).");
            return null;
        }

        int supplierId;
        try {
            supplierId = Integer.parseInt(dialog.getSupplierIdString());
            if (supplierId <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid Supplier ID (e.g. 1).");
            return null;
        }

        int shelfId;
        try {
            shelfId = Integer.parseInt(dialog.getShelfIdString());
            if (shelfId <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid Shelf ID (e.g. 1).");
            return null;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(dialog.getQuantityString());
            if (quantity < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid quantity (0 or greater).");
            return null;
        }

        LocalDate expirationDate = null;
        String expStr = dialog.getExpirationDateString();
        if (!expStr.isEmpty()) {
            try {
                expirationDate = LocalDate.parse(expStr);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid Expiration Date (YYYY-MM-DD) or leave blank.");
                return null;
            }
        }

        LocalDate restockDate;
        String restockStr = dialog.getRestockDateString();
        try {
            restockDate = LocalDate.parse(restockStr);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid Restock Date (YYYY-MM-DD).");
            return null;
        }

        return new Inventory(
            inventoryId,
            productCode,
            supplierId,
            shelfId,
            quantity,
            dialog.getInventoryLocation(),
            expirationDate,
            restockDate
        );
    }

    // Discontinued Product Report
    private void openDiscontinuedReportDialog() {
        ReportDialogDiscontinuedProduct dialog = new ReportDialogDiscontinuedProduct(view, true);

        Runnable generateAction = () -> {
            int year;
            try {
                year = Integer.parseInt(dialog.getYearString());
                if (year < 1900 || year > 2100) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid 4-digit year (e.g. 2026).");
                return;
            }

            int month = dialog.getSelectedMonthNumber();
            String monthName = dialog.getSelectedMonthName();

            List<Object[]> rows = sql.getDiscontinuedProductReport(month, year);
            dialog.setReportRowData(rows);
            dialog.setReportTitle(
                "Discontinued Product Report",
                "For " + monthName + " " + year + " (" + rows.size() + " record" + (rows.size() == 1 ? "" : "s") + " found)"
            );
        };

        dialog.getGenerateButton().addActionListener(e -> generateAction.run());
        generateAction.run(); // Populate immediately for the default month & year

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    // product expiration report
    private void openExpirationReportDialog() 
    {
        ReportDialogProductExpiration dialog = new ReportDialogProductExpiration(view, true);

        Runnable generateAction = () -> {
            int year;
            try {
                year = Integer.parseInt(dialog.getYearString());
                if (year < 1900 || year > 2100) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid 4-digit year (e.g. 2026).");
                return;
            }

            int month = dialog.getSelectedMonthNumber();
            String monthName = dialog.getSelectedMonthName();

            List<Object[]> rows = sql.getExpiringProductReport(month, year);
            dialog.setReportRowData(rows);
            dialog.setReportTitle(
                "Product Expiration Report",
                "Expiring within 30 days of " + monthName + " 1, " + year
                    + " (" + rows.size() + " record" + (rows.size() == 1 ? "" : "s") + " found)"
            );
        };

        dialog.getGenerateButton().addActionListener(e -> generateAction.run());
        generateAction.run();

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    // Inventory Status Report
    private void openInventoryStatusReportDialog() {
        ReportDialogInventoryStatus dialog = new ReportDialogInventoryStatus(view, true);

        Runnable generateAction = () -> {
            int year;
            try {
                year = Integer.parseInt(dialog.getYearString());
                if (year < 1900 || year > 2100) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid 4-digit year (e.g. 2026).");
                return;
            }

            int month = dialog.getSelectedMonthNumber();
            String monthName = dialog.getSelectedMonthName();

            List<Object[]> rows = sql.getInventoryStatusReport(month, year);
            dialog.setReportRowData(rows);
            dialog.setReportTitle(
                "Inventory Status Report",
                "For " + monthName + " " + year + " (" + rows.size() + " record" + (rows.size() == 1 ? "" : "s") + " found)"
            );
        };

        dialog.getGenerateButton().addActionListener(e -> generateAction.run());
        generateAction.run(); // Populate immediately for the default month & year

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }
}