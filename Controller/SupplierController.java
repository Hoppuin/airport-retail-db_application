package Controller;

import Model.supplier.Supplier;
import Model.supplier.SupplierSQL;
import Model.supplier.SupplierStatus;
import View.AddSupplierDialog;
import View.MainView;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class SupplierController 
{
    private final MainView view;
    private final SupplierSQL sql = new SupplierSQL();

    public SupplierController(MainView view) 
    {
        this.view = view;
        view.setAddSupplierListener(e -> openAddDialog());
        view.setDeleteSupplierListener(this::deleteSupplier);
        view.setEditSupplierListener(this::openEditDialog);
        view.setFilterSupplierListener(this::loadSuppliers);
        loadSuppliers();
    }



    // Add
    private void openAddDialog() 
    {
        AddSupplierDialog dialog = new AddSupplierDialog(view, true);

        dialog.getAddButton().addActionListener(e -> {
            if (!isInputValid(dialog)) 
                return;

            Supplier supplier = new Supplier(0, dialog.getSupplierName(), dialog.getContactNumber(), dialog.getEmail(), dialog.getAddress(), toStatus(dialog.getSupplierStatus()));

            // for duplicates
            if (!sql.add(supplier)) 
            {
                JOptionPane.showMessageDialog(dialog, "Could not add supplier. The name may already exist.");
                return;
            }

            loadSuppliers();
            JOptionPane.showMessageDialog(view, "Supplier addded successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }


    // Delete
    private void deleteSupplier(int row) 
    {
        Object[] rowData = view.getSupplierRow(row);
        int id = Integer.parseInt(String.valueOf(rowData[0]));
        String name = String.valueOf(rowData[1]);

        int choice = JOptionPane.showConfirmDialog(view,
                "Delete \"" + name + "\" (ID " + id + ")?\nThis cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            sql.delete(id);
            loadSuppliers();
            JOptionPane.showMessageDialog(view, "Supplier deleted successfully.");
        }
    }



    // Edit
    private void openEditDialog(int row) 
    {
        Object[] rowData = view.getSupplierRow(row);

        AddSupplierDialog dialog = new AddSupplierDialog(view, true);
        dialog.setEditMode(
            String.valueOf(rowData[0]), String.valueOf(rowData[1]), String.valueOf(rowData[2]),
            String.valueOf(rowData[3]), String.valueOf(rowData[4]), String.valueOf(rowData[5]));

        dialog.getAddButton().addActionListener(e -> {
            if (!isInputValid(dialog)) 
                return;

            int id = Integer.parseInt(String.valueOf(rowData[0]));

            Supplier supplier = new Supplier(id, dialog.getSupplierName(), dialog.getContactNumber(),
                                    dialog.getEmail(), dialog.getAddress(),
                                    toStatus(dialog.getSupplierStatus()));

            // for duplicates
            if (!sql.update(supplier)) 
            {
                JOptionPane.showMessageDialog(dialog, "Could not update supplier. The name may already exist.");
                return;
            }

            loadSuppliers();
            JOptionPane.showMessageDialog(view, "Supplier changed successfully.");
            dialog.dispose();
        });

        dialog.setLocationRelativeTo(view);
        dialog.setVisible(true);
    }



    // Load / Filter
    private void loadSuppliers() 
    {
        List<Object[]> rowData = new ArrayList<>();
        List<Supplier> suppliers = sql.getByFilter(

        view.getSupplierSearchText(),
        view.getSupplierAddressFilter(),
        toStatus(view.getSupplierStatusFilter()));

        for (Supplier supplier : suppliers) 
        {
            rowData.add(new Object[]{
                supplier.getSupplierId(),
                supplier.getSupplierName(),
                supplier.getContactNumber(),
                supplier.getEmail(),
                supplier.getAddress(),
                toDisplay(supplier.getStatus()),
                null,
                null
            });
        }
        view.setSupplierRowData(rowData);
    }



    // Helpers
    private boolean isInputValid(AddSupplierDialog dialog) 
    {
        if (dialog.getSupplierName().isEmpty()) 
        {
            JOptionPane.showMessageDialog(dialog, "Supplier name is required.");
            return false;
        }
        if (dialog.getContactNumber().isEmpty()) 
        {
            JOptionPane.showMessageDialog(dialog, "Contact number is required.");
            return false;
        }
        if (!dialog.getContactNumber().matches("[0-9 +\\-]{7,15}")) 
        {
            JOptionPane.showMessageDialog(dialog, "Enter a valid contact number (e.g. 0912 345 6789).");
            return false;
        }
        if (!dialog.getEmail().isEmpty() && !dialog.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) 
        {
            JOptionPane.showMessageDialog(dialog, "Enter a valid email (e.g. supplier@gmail.com).");
            return false;
        }
        if (dialog.getAddress().isEmpty()) 
        {
            JOptionPane.showMessageDialog(dialog, "Address is required.");
            return false;
        }
        return true;
    }

    // "Active" -> ACTIVE; "All"/null/empty -> null (no filter)
    private SupplierStatus toStatus(String text) 
    {
        if (text == null || text.isEmpty() || text.equalsIgnoreCase("All"))
            return null;
        return SupplierStatus.valueOf(text.toUpperCase());
    }

    // ACTIVE -> "Active"
    private String toDisplay(SupplierStatus status) 
    {
        String s = status.name();
        return s.charAt(0) + s.substring(1).toLowerCase();
    }
}
