package Controller;

import Model.product.Product;
import Model.product.ProductSQL;
import Model.shelf.Shelf;
import Model.shelf.ShelfSQL;
import Model.shelf.ShelfStatus;
import Model.shelf.ShelfReport;
import View.ReportDialogShelf;
import View.AddShelfDialog;
import View.MainView;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ShelfController {
    private final MainView view;
    private final ShelfSQL sql = new ShelfSQL();
    private final ProductSQL productSql = new ProductSQL();

    public ShelfController(MainView view) {
        this.view = view;
        view.setAddShelfListener(e -> openAddDialog());
        view.setDeleteShelfListener(this::deleteShelf);
        view.setEditShelfListener(this::openEditDialog);
        view.setFilterShelfListener(this::loadShelves);
        view.setGenerateShelfReportListener(e -> openReportDialog());
        loadShelves();
    }



    // Product codes for the dropdown
    private List<String> getProductCodes() {
        List<String> codes = new ArrayList<>();
        for (Product p : productSql.getByFilter("", "All", "All")) {
            codes.add(String.valueOf(p.getProductCode()));
        }
        return codes;
    }

    // Add
    private void openAddDialog() {
        AddShelfDialog dialog = new AddShelfDialog(view, true);
        dialog.setProductCodes(getProductCodes());

        dialog.getAddButton().addActionListener(e -> {
            int productCode;
            try {
                productCode = Integer.parseInt(dialog.getProductCodeString());
                if (productCode <= 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid product code (e.g. 1001).");
                return;
            }

            int quantity;
            try {
                quantity = Integer.parseInt(dialog.getQuantityString());
                if (quantity < 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid quantity (0 or more).");
                return;
            }

            int capacity;
            try {
                capacity = Integer.parseInt(dialog.getCapacityString());
                if (capacity <= 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid capacity (more than 0).");
                return;
            }

            if (quantity > capacity) {
                JOptionPane.showMessageDialog(dialog, "Quantity cannot be more than the capacity.");
                return;
            }

            // last restocked date is optional (blank = never restocked)
            Date lastRestocked = null;
            String dateText = dialog.getLastRestockedString();
            if (!dateText.isEmpty()) {
                try {
                    LocalDate date = LocalDate.parse(dateText);
                    if (date.isAfter(LocalDate.now())) {
                        JOptionPane.showMessageDialog(dialog, "Last restocked date cannot be in the future.");
                        return;
                    }
                    lastRestocked = Date.valueOf(date);
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(dialog, "Enter the date as YYYY-MM-DD (e.g. 2026-11-30).");
                    return;
                }
            }

            // location combo box is "aisle no.-position", e.g. "A1-B"
            String[] location = dialog.getShelfLocation().split("-");

            Shelf shelf = new Shelf(0, productCode, location[0], location[1], quantity, capacity,
                    ShelfStatus.compute(quantity, capacity), lastRestocked);

            if (!sql.add(shelf)) {
                JOptionPane.showMessageDialog(dialog, "Could not add shelf.");
                return;
            }

            loadShelves();
            JOptionPane.showMessageDialog(view, "Shelf added successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }



    // Delete
    private void deleteShelf(int row) {
        Object[] rowData = view.getShelfRow(row);
        int id = Integer.parseInt(String.valueOf(rowData[0]));
        String location = String.valueOf(rowData[1]);

        int choice = JOptionPane.showConfirmDialog(view,
                "Delete shelf " + id + " (" + location + ")?\nThis cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            // inventory records still point to this shelf
            if (!sql.delete(id)) {
                JOptionPane.showMessageDialog(view, "Could not delete shelf. It is still used by inventory records.");
                return;
            }
            loadShelves();
            JOptionPane.showMessageDialog(view, "Shelf deleted successfully.");
        }
    }



    // Edit
    private void openEditDialog(int row) {
        Object[] rowData = view.getShelfRow(row);

        AddShelfDialog dialog = new AddShelfDialog(view, true);
        dialog.setProductCodes(getProductCodes());
        // order must match your AddShelfDialog.setEditMode(...) parameters
        dialog.setEditMode(
            String.valueOf(rowData[0]), String.valueOf(rowData[1]), String.valueOf(rowData[2]),
            String.valueOf(rowData[3]), String.valueOf(rowData[4]), String.valueOf(rowData[6]));

        dialog.getAddButton().addActionListener(e -> {
            int productCode;
            try {
                productCode = Integer.parseInt(dialog.getProductCodeString());
                if (productCode <= 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid product code (e.g. 1001).");
                return;
            }

            int quantity;
            try {
                quantity = Integer.parseInt(dialog.getQuantityString());
                if (quantity < 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid quantity (0 or more).");
                return;
            }

            int capacity;
            try {
                capacity = Integer.parseInt(dialog.getCapacityString());
                if (capacity <= 0)
                    throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Enter a valid capacity (more than 0).");
                return;
            }

            if (quantity > capacity) {
                JOptionPane.showMessageDialog(dialog, "Quantity cannot be more than the capacity.");
                return;
            }

            // last restocked date is optional (blank = never restocked)
            Date lastRestocked = null;
            String dateText = dialog.getLastRestockedString();
            if (!dateText.isEmpty()) {
                try {
                    LocalDate date = LocalDate.parse(dateText);
                    if (date.isAfter(LocalDate.now())) {
                        JOptionPane.showMessageDialog(dialog, "Last restocked date cannot be in the future.");
                        return;
                    }
                    lastRestocked = Date.valueOf(date);
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(dialog, "Enter the date as YYYY-MM-DD (e.g. 2026-11-30).");
                    return;
                }
            }

            // location combo box is "aisle no.-position", e.g. "A1-B"
            String[] location = dialog.getShelfLocation().split("-");

            int id = Integer.parseInt(String.valueOf(rowData[0]));

            Shelf shelf = new Shelf(id, productCode, location[0], location[1], quantity, capacity,
                    ShelfStatus.compute(quantity, capacity), lastRestocked);

            if (!sql.update(shelf)) {
                JOptionPane.showMessageDialog(dialog, "Could not update shelf.");
                return;
            }

            loadShelves();
            JOptionPane.showMessageDialog(view, "Shelf changed successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }



    // Load / Filter
    private void loadShelves() {
        List<Object[]> rowData = new ArrayList<>();
        List<Shelf> shelves = sql.getByFilter(

        view.getShelfSearchText(),
        view.getShelfLocationFilter(),
        view.getShelfStatusFilter());

        for (Shelf shelf : shelves) {
            rowData.add(new Object[]{
                shelf.getShelfId(),
                shelf.getLocation(),
                shelf.getProductCode(),
                shelf.getQuantityOnShelf(),
                shelf.getCapacity(),
                shelf.getStatus().getLabel(),
                shelf.getLastRestockedDate() == null ? "" : shelf.getLastRestockedDate().toString(),
                null,
                null
            });
        }
        view.setShelfRowData(rowData);
    }



    // Shelf Report
    private void openReportDialog() {
        ReportDialogShelf dialog = new ReportDialogShelf(view, true);
        dialog.getGenerateButton().addActionListener(e -> loadReport(dialog));

        loadReport(dialog);
        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }

    private void loadReport(ReportDialogShelf dialog) {
        int year;
        int month = dialog.getMonth();

        try {
            year = Integer.parseInt(dialog.getYearString());
            if (year < 2000 || year > 2100)
                throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "Enter a valid year (e.g. 2026).");
            return;
        }

        List<Object[]> rowData = new ArrayList<>();
        int flagged = 0;

        for (ShelfReport row : sql.getStockingReport(month, year)) {
            if (row.needsRestock())
                flagged++;

            rowData.add(new Object[]{
                row.getLocation(),
                row.getProductName(),
                row.getProductCategory(),
                row.getCapacity(),
                row.getQuantityOnShelf(),
                String.format("%.1f%%", row.getPercentFilled()),
                row.needsRestock() ? "Needs Restock" : "",
                row.getQuantityNeeded()
            });
        }

        String monthString = java.time.Month.of(dialog.getMonth())
                .getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH);

        dialog.setReportTitle("Shelf Stocking Report - " + monthString + " " + year,
                rowData.size() + " shelves, " + flagged + " need restocking (below "
                + ShelfStatus.LOW_THRESHOLD_PERCENT + "% filled)");
        dialog.setReportRowData(rowData);
    }
}
