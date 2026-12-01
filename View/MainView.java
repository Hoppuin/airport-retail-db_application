/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author John Andrei Adrias
 */

package View;
import java.awt.Dimension;
import java.util.function.IntConsumer;

public class MainView extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainView.class.getName());

    /**
     * Creates new form NewJFrame
     */
    public MainView() {
        initComponents();

        tbl_product.setDefaultEditor(Object.class, null);
        tbl_shelf.setDefaultEditor(Object.class, null);
        tbl_inventory.setDefaultEditor(Object.class, null);
        tbl_supplier.setDefaultEditor(Object.class, null);

        pack();
        setMinimumSize(new Dimension(915, 585));
    }



    // NOTE FOR MY GROUP MEMBERS: LAGAY NIYO HERE YUNG MGA AADD NIYO SA CODE DONT TOUCH YUNG GENERATED NG NETBEANS BELOW THIS

    // -------------------------------------------------- PRODUCT --------------------------------------------------
    // Fills the product table
    public void setProductRowData(java.util.List<Object[]> rowData) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tbl_product.getModel();
        model.setRowCount(0);
        for (Object[] row : rowData) model.addRow(row);
    }

    // Returns all values of one product table row
    public Object[] getProductRow(int row) {
        javax.swing.table.TableModel model = tbl_product.getModel();
        Object[] rowData = new Object[model.getColumnCount()];

        for (int i = 0; i < rowData.length; i++) {
            rowData[i] = model.getValueAt(row, i);
        }

        return rowData;
    }

    // Getters for the filters (to be used by the controller)
    public String getProductSearchText() { 
        return txt_productSearch.getText().trim(); 
    }

    public String getProductCategoryFilter() { 
        return (String)cmb_productCategory.getSelectedItem(); 
    }

    public String getProductStatusFilter() { 
        return (String)cmb_productStatus.getSelectedItem(); 
    }

    // Click handler for the search box and filter dropdowns
    public void setFilterProductListener(Runnable listener) {
        txt_productSearch.addActionListener(e -> listener.run());
        cmb_productCategory.addActionListener(e -> listener.run());
        cmb_productStatus.addActionListener(e -> listener.run());
    }

    // Click Handler for the add button
    public void setAddProductListener(java.awt.event.ActionListener listener) {
        btn_addProduct.addActionListener(listener);
    }

    // Click handler for the edit (pencil) button column
    public void setEditProductListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_product, 6, "/images/pencil.png", listener);
    }
    // Click handler for the delete (trash) button column
    public void setDeleteProductListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_product, 7, "/images/trash.png", listener);
    }


    
    // -------------------------------------------------- INVENTORY --------------------------------------------------

    // Fills the inventory table
    public void setInventoryRowData(java.util.List<Object[]> rowData) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tbl_inventory.getModel();
        model.setRowCount(0);
        for (Object[] row : rowData) model.addRow(row);
    }

    // Returns all values of one inventory table row
    public Object[] getInventoryRow(int row) {
        javax.swing.table.TableModel model = tbl_inventory.getModel();
        Object[] rowData = new Object[model.getColumnCount()];

        for (int i = 0; i < rowData.length; i++) {
            rowData[i] = model.getValueAt(row, i);
        }

        return rowData;
    }

    // Getters for the filters (to be used by the controller)
    public String getInventorySearchText() {
        return txt_inventorySearch.getText().trim();
    }

    public String getInventoryLocationFilter() {
        return (String) cmb_inventoryLocation.getSelectedItem();
    }

    public String getInventoryRestockMonthFilter() {
        return (String) cmb_inventoryRestockMonth.getSelectedItem();
    }

    // Click handler for the search box and filter dropdowns
    public void setFilterInventoryListener(Runnable listener) {
        txt_inventorySearch.addActionListener(e -> listener.run());
        cmb_inventoryLocation.addActionListener(e -> listener.run());
        cmb_inventoryRestockMonth.addActionListener(e -> listener.run());
    }

    // Click handler for the add button
    public void setAddInventoryListener(java.awt.event.ActionListener listener) {
        btn_addInventory.addActionListener(listener);
    }

    // Click handler for the edit (pencil) button column
    public void setEditInventoryListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_inventory, 8, "/images/pencil.png", listener);
    }

    // Click handler for the delete (trash) button column
    public void setDeleteInventoryListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_inventory, 9, "/images/trash.png", listener);
    }

    // Click handler for the Generate Report button on the Inventory tab
    public void setGenerateInventoryStatusReportListener(java.awt.event.ActionListener listener) {
        btn_generateInventoryStatusReport.addActionListener(listener);
    }

    public void setGenerateProductExpirationReportListener(java.awt.event.ActionListener listener) {
        btn_generateProductExpirationReport.addActionListener(listener);
    }

    public void setGenerateDiscontinuedReportListener(java.awt.event.ActionListener listener) {
        btn_generateDiscontinuedReport.addActionListener(listener);
    }


    // -------------------------------------------------- SHELF --------------------------------------------------
    // Fills the shelf table
    public void setShelfRowData(java.util.List<Object[]> rowData) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tbl_shelf.getModel();
        model.setRowCount(0);
        for (Object[] row : rowData) model.addRow(row);
    }

    // Returns all values of one shelf table row
    public Object[] getShelfRow(int row) {
        javax.swing.table.TableModel model = tbl_shelf.getModel();
        Object[] rowData = new Object[model.getColumnCount()];

        for (int i = 0; i < rowData.length; i++) {
            rowData[i] = model.getValueAt(row, i);
        }

        return rowData;
    }

    // Getters for the filters (to be used by the controller)
    public String getShelfSearchText() { 
        return txt_shelfSearch.getText().trim(); 
    }

    public String getShelfLocationFilter() { 
        return (String)cmb_shelfLocation.getSelectedItem(); 
    }

    public String getShelfStatusFilter() { 
        return (String)cmb_shelfStatus.getSelectedItem(); 
    }

    // Click handler for the search box and filter dropdowns
    public void setFilterShelfListener(Runnable listener) {
        txt_shelfSearch.addActionListener(e -> listener.run());
        cmb_shelfLocation.addActionListener(e -> listener.run());
        cmb_shelfStatus.addActionListener(e -> listener.run());
    }

    // Click Handler for the add button
    public void setAddShelfListener(java.awt.event.ActionListener listener) {
        btn_addShelf.addActionListener(listener);
    }

    // Click handler for the edit (pencil) button column
    public void setEditShelfListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_shelf, 7, "/images/pencil.png", listener);
    }
    // Click handler for the delete (trash) button column
    public void setDeleteShelfListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_shelf, 8, "/images/trash.png", listener);
    }
    // Click handler for the Generate Report button
    public void setGenerateShelfReportListener(java.awt.event.ActionListener listener) {
        btn_generateShelfReport.addActionListener(listener);
    }


    // -------------------------------------------------- SUPPLIER --------------------------------------------------
    public void setSupplierRowData(java.util.List<Object[]> rowData) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tbl_supplier.getModel();
        model.setRowCount(0);
        for (Object[] row : rowData) model.addRow(row);
    }

    // Returns all values of one supplier table row
    public Object[] getSupplierRow(int row) {
        javax.swing.table.TableModel model = tbl_supplier.getModel();
        Object[] rowData = new Object[model.getColumnCount()];

        for (int i = 0; i < rowData.length; i++) {
            rowData[i] = model.getValueAt(row, i);
        }

        return rowData;
    }

    // Getters for the filters (to be used by the controller)
    public String getSupplierSearchText() {
        return txt_supplierSearch.getText().trim();
    }

    public String getSupplierAddressFilter() {
        return (String) cmb_supplierAddress.getSelectedItem();
    }

    public String getSupplierStatusFilter() {
        return (String) cmb_supplierStatus.getSelectedItem();
    }

    // Click handler for the search box and filter dropdowns
    public void setFilterSupplierListener(Runnable listener) {
        txt_supplierSearch.addActionListener(e -> listener.run());
        cmb_supplierAddress.addActionListener(e -> listener.run());
        cmb_supplierStatus.addActionListener(e -> listener.run());
    }

    // Click handler for the add button
    public void setAddSupplierListener(java.awt.event.ActionListener listener) {
        btn_addSupplier.addActionListener(listener);
    }

    // Click handler for the edit (pencil) button column
    public void setEditSupplierListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_supplier, 6, "/images/pencil.png", listener);
    }

    // Click handler for the delete (trash) button column
    public void setDeleteSupplierListener(IntConsumer listener) {
        EditButtonColumn.install(tbl_supplier, 7, "/images/trash.png", listener);
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        pnl_header = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        tabs_main = new javax.swing.JTabbedPane();
        pnl_productTab = new javax.swing.JPanel();
        pnl_product = new javax.swing.JPanel();
        pnl_productHeader = new javax.swing.JPanel();
        lbl_productTitle = new javax.swing.JLabel();
        lbl_productSubtitle = new javax.swing.JLabel();
        pnl_productToolbar = new javax.swing.JPanel();
        lbl_productSearch = new javax.swing.JLabel();
        txt_productSearch = new javax.swing.JTextField();
        pnl_productFilters = new javax.swing.JPanel();
        lbl_productCategory = new javax.swing.JLabel();
        cmb_productCategory = new javax.swing.JComboBox<>();
        lbl_productStatus = new javax.swing.JLabel();
        cmb_productStatus = new javax.swing.JComboBox<>();
        btn_addProduct = new javax.swing.JButton();
        scr_product = new javax.swing.JScrollPane();
        tbl_product = new javax.swing.JTable();
        tbl_product.getTableHeader().setBackground(new java.awt.Color(3, 148, 130));  
        tbl_product.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        pnl_shelfTab = new javax.swing.JPanel();
        pnl_shelf = new javax.swing.JPanel();
        pnl_shelfHeader = new javax.swing.JPanel();
        lbl_shelfTitle = new javax.swing.JLabel();
        lbl_shelfSubtitle = new javax.swing.JLabel();
        btn_generateShelfReport = new javax.swing.JButton();
        pnl_shelfToolbar = new javax.swing.JPanel();
        lbl_shelfSearch = new javax.swing.JLabel();
        txt_shelfSearch = new javax.swing.JTextField();
        pnl_shelfFilters = new javax.swing.JPanel();
        lbl_shelfLocation = new javax.swing.JLabel();
        cmb_shelfLocation = new javax.swing.JComboBox<>();
        lbl_shelfStatus = new javax.swing.JLabel();
        cmb_shelfStatus = new javax.swing.JComboBox<>();
        btn_addShelf = new javax.swing.JButton();
        scr_shelf = new javax.swing.JScrollPane();
        tbl_shelf = new javax.swing.JTable();
        tbl_shelf.getTableHeader().setBackground(new java.awt.Color(3, 148, 130));    
        tbl_shelf.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        pnl_inventoryTab = new javax.swing.JPanel();
        pnl_inventory = new javax.swing.JPanel();
        pnl_inventoryHeader = new javax.swing.JPanel();
        lbl_inventoryTitle = new javax.swing.JLabel();
        lbl_inventorySubtitle = new javax.swing.JLabel();
        btn_generateInventoryStatusReport = new javax.swing.JButton();
        btn_generateProductExpirationReport = new javax.swing.JButton();
        btn_generateDiscontinuedReport = new javax.swing.JButton();
        pnl_inventoryToolbar = new javax.swing.JPanel();
        lbl_inventorySearch = new javax.swing.JLabel();
        txt_inventorySearch = new javax.swing.JTextField();
        pnl_inventoryFilters = new javax.swing.JPanel();
        lbl_inventoryLocation = new javax.swing.JLabel();
        lbl_inventoryRestock = new javax.swing.JLabel();
        cmb_inventoryLocation = new javax.swing.JComboBox<>();
        cmb_inventoryRestockMonth = new javax.swing.JComboBox<>();
        btn_addInventory = new javax.swing.JButton();
        scr_inventory = new javax.swing.JScrollPane();
        tbl_inventory = new javax.swing.JTable();
        tbl_inventory.getTableHeader().setBackground(new java.awt.Color(3, 148, 130));    
        tbl_inventory.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));
        pnl_supplierTab = new javax.swing.JPanel();
        pnl_supplier = new javax.swing.JPanel();
        pnl_supplierHeader = new javax.swing.JPanel();
        lbl_supplierTitle = new javax.swing.JLabel();
        lbl_supplierSubtitle = new javax.swing.JLabel();
        pnl_supplierToolbar = new javax.swing.JPanel();
        lbl_supplierSearch = new javax.swing.JLabel();
        txt_supplierSearch = new javax.swing.JTextField();
        pnl_supplierFilters = new javax.swing.JPanel();
        lbl_supplierAddress = new javax.swing.JLabel();
        cmb_supplierAddress = new javax.swing.JComboBox<>();
        lbl_supplierStatus = new javax.swing.JLabel();
        cmb_supplierStatus = new javax.swing.JComboBox<>();
        btn_addSupplier = new javax.swing.JButton();
        scr_supplier = new javax.swing.JScrollPane();
        tbl_supplier = new javax.swing.JTable();
        tbl_supplier.getTableHeader().setBackground(new java.awt.Color(3, 148, 130));  
        tbl_supplier.getTableHeader().setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnl_header.setBackground(new java.awt.Color(3, 148, 130));
        pnl_header.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        pnl_header.setPreferredSize(new java.awt.Dimension(900, 70));

        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Untitled design (16).png"))); // NOI18N
        lbl_logo.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));
        lbl_logo.setPreferredSize(new java.awt.Dimension(76, 72));

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 440, Short.MAX_VALUE))
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        tabs_main.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        pnl_productTab.setBackground(new java.awt.Color(245, 247, 251));

        pnl_product.setBackground(new java.awt.Color(245, 247, 251));
        pnl_product.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        pnl_product.setPreferredSize(new java.awt.Dimension(874, 452));

        pnl_productHeader.setBackground(new java.awt.Color(245, 247, 251));
        pnl_productHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_productHeader.setRequestFocusEnabled(false);

        lbl_productTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_productTitle.setText("Product Management");

        lbl_productSubtitle.setForeground(new java.awt.Color(102, 102, 102));
        lbl_productSubtitle.setText("Manage product records, including codes, names, categories, descriptions, prices, and discontinued status");

        javax.swing.GroupLayout pnl_productHeaderLayout = new javax.swing.GroupLayout(pnl_productHeader);
        pnl_productHeader.setLayout(pnl_productHeaderLayout);
        pnl_productHeaderLayout.setHorizontalGroup(
            pnl_productHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productHeaderLayout.createSequentialGroup()
                .addGroup(pnl_productHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_productTitle)
                    .addComponent(lbl_productSubtitle))
                .addContainerGap())
        );
        pnl_productHeaderLayout.setVerticalGroup(
            pnl_productHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productHeaderLayout.createSequentialGroup()
                .addComponent(lbl_productTitle)
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(lbl_productSubtitle))
        );

        pnl_productToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnl_productToolbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        lbl_productSearch.setBackground(new java.awt.Color(255, 255, 255));
        lbl_productSearch.setText("Search");
        lbl_productSearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 10));

        txt_productSearch.putClientProperty("JTextField.placeholderText", "name or product code...");
        txt_productSearch.setPreferredSize(new java.awt.Dimension(65, 22));
        txt_productSearch.addActionListener(this::txt_productSearchActionPerformed);

        pnl_productFilters.setBackground(new java.awt.Color(255, 255, 255));
        pnl_productFilters.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_productFilters.setPreferredSize(new java.awt.Dimension(500, 22));

        lbl_productCategory.setText("Category:");

        cmb_productCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Snacks", "Beverages", "Confectionery", "Personal Care", "Souvenirs" }));
        cmb_productCategory.setPreferredSize(new java.awt.Dimension(110, 20));
        cmb_productCategory.addActionListener(this::cmb_productCategoryActionPerformed);

        lbl_productStatus.setText("Status:");

        cmb_productStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Active", "Discontinued" }));
        cmb_productStatus.setPreferredSize(new java.awt.Dimension(105, 20));
        cmb_productStatus.addActionListener(this::cmb_productStatusActionPerformed);

        btn_addProduct.setBackground(new java.awt.Color(3, 148, 130));
        btn_addProduct.setForeground(new java.awt.Color(255, 255, 255));
        btn_addProduct.setText("+ Add Product");
        btn_addProduct.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_productFiltersLayout = new javax.swing.GroupLayout(pnl_productFilters);
        pnl_productFilters.setLayout(pnl_productFiltersLayout);
        pnl_productFiltersLayout.setHorizontalGroup(
            pnl_productFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_productCategory)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_productCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_productStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_productStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addComponent(btn_addProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_productFiltersLayout.setVerticalGroup(
            pnl_productFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_productFiltersLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(pnl_productFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_productCategory)
                    .addComponent(cmb_productCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_productStatus)
                    .addComponent(cmb_productStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_addProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout pnl_productToolbarLayout = new javax.swing.GroupLayout(pnl_productToolbar);
        pnl_productToolbar.setLayout(pnl_productToolbarLayout);
        pnl_productToolbarLayout.setHorizontalGroup(
            pnl_productToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productToolbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_productSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_productSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_productFilters, javax.swing.GroupLayout.DEFAULT_SIZE, 506, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_productToolbarLayout.setVerticalGroup(
            pnl_productToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productToolbarLayout.createSequentialGroup()
                .addGroup(pnl_productToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_productToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_productSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_productSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnl_productFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        scr_product.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        tbl_product.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));
        tbl_product.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product Code", "Name", "Category", "Description", "Price", "Status", "", ""
            }
        ));
        tbl_product.getTableHeader().setReorderingAllowed(false);
        scr_product.setViewportView(tbl_product);
        if (tbl_product.getColumnModel().getColumnCount() > 0) {
            tbl_product.getColumnModel().getColumn(6).setMinWidth(40);
            tbl_product.getColumnModel().getColumn(6).setPreferredWidth(40);
            tbl_product.getColumnModel().getColumn(6).setMaxWidth(40);
            tbl_product.getColumnModel().getColumn(7).setMinWidth(40);
            tbl_product.getColumnModel().getColumn(7).setPreferredWidth(40);
            tbl_product.getColumnModel().getColumn(7).setMaxWidth(40);
        }

        javax.swing.GroupLayout pnl_productLayout = new javax.swing.GroupLayout(pnl_product);
        pnl_product.setLayout(pnl_productLayout);
        pnl_productLayout.setHorizontalGroup(
            pnl_productLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scr_product)
            .addComponent(pnl_productToolbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnl_productHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_productLayout.setVerticalGroup(
            pnl_productLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_productHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_productToolbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scr_product, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_productTabLayout = new javax.swing.GroupLayout(pnl_productTab);
        pnl_productTab.setLayout(pnl_productTabLayout);
        pnl_productTabLayout.setHorizontalGroup(
            pnl_productTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productTabLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pnl_product, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pnl_productTabLayout.setVerticalGroup(
            pnl_productTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_productTabLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_product, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        tabs_main.addTab("Product", pnl_productTab);

        pnl_shelfTab.setBackground(new java.awt.Color(245, 247, 251));
        pnl_shelfTab.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N

        pnl_shelf.setBackground(new java.awt.Color(245, 247, 251));
        pnl_shelf.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        pnl_shelf.setPreferredSize(new java.awt.Dimension(874, 452));

        pnl_shelfHeader.setBackground(new java.awt.Color(245, 247, 251));
        pnl_shelfHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_shelfHeader.setRequestFocusEnabled(false);

        lbl_shelfTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_shelfTitle.setText("Shelf Management");

        lbl_shelfSubtitle.setForeground(new java.awt.Color(102, 102, 102));
        lbl_shelfSubtitle.setText("Manage shelf locations and monitor stock levels, capacity, status, and the last restocked date of each shelf");

        btn_generateShelfReport.setBackground(new java.awt.Color(3, 148, 130));
        btn_generateShelfReport.setForeground(new java.awt.Color(255, 255, 255));
        btn_generateShelfReport.setText("Stocking Report");
        btn_generateShelfReport.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_shelfHeaderLayout = new javax.swing.GroupLayout(pnl_shelfHeader);
        pnl_shelfHeader.setLayout(pnl_shelfHeaderLayout);
        pnl_shelfHeaderLayout.setHorizontalGroup(
            pnl_shelfHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfHeaderLayout.createSequentialGroup()
                .addGroup(pnl_shelfHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_shelfTitle)
                    .addComponent(lbl_shelfSubtitle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_generateShelfReport, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_shelfHeaderLayout.setVerticalGroup(
            pnl_shelfHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfHeaderLayout.createSequentialGroup()
                .addComponent(lbl_shelfTitle)
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(lbl_shelfSubtitle))
            .addGroup(pnl_shelfHeaderLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(btn_generateShelfReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnl_shelfToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnl_shelfToolbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        lbl_shelfSearch.setBackground(new java.awt.Color(255, 255, 255));
        lbl_shelfSearch.setText("Search");
        lbl_shelfSearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 10));

        txt_shelfSearch.putClientProperty("JTextField.placeholderText", "shelf ID or product code...");
        txt_shelfSearch.setPreferredSize(new java.awt.Dimension(65, 22));
        txt_shelfSearch.addActionListener(this::txt_shelfSearchActionPerformed);

        pnl_shelfFilters.setBackground(new java.awt.Color(255, 255, 255));
        pnl_shelfFilters.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_shelfFilters.setPreferredSize(new java.awt.Dimension(500, 22));

        lbl_shelfLocation.setText("Location:");

        cmb_shelfLocation.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "A1-A", "A1-B", "A1-C", "A2-A", "A2-B", "A2-C", "A3-A", "A3-B", "A3-C" }));
        cmb_shelfLocation.setPreferredSize(new java.awt.Dimension(110, 20));
        cmb_shelfLocation.addActionListener(this::cmb_shelfLocationActionPerformed);

        lbl_shelfStatus.setText("Status:");

        cmb_shelfStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Stocked", "Low", "Empty" }));
        cmb_shelfStatus.setPreferredSize(new java.awt.Dimension(105, 20));
        cmb_shelfStatus.addActionListener(this::cmb_shelfStatusActionPerformed);

        btn_addShelf.setBackground(new java.awt.Color(3, 148, 130));
        btn_addShelf.setForeground(new java.awt.Color(255, 255, 255));
        btn_addShelf.setText("+ Add Shelf");
        btn_addShelf.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_shelfFiltersLayout = new javax.swing.GroupLayout(pnl_shelfFilters);
        pnl_shelfFilters.setLayout(pnl_shelfFiltersLayout);
        pnl_shelfFiltersLayout.setHorizontalGroup(
            pnl_shelfFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_shelfLocation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_shelfLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_shelfStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_shelfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addComponent(btn_addShelf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_shelfFiltersLayout.setVerticalGroup(
            pnl_shelfFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_shelfFiltersLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(pnl_shelfFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_shelfLocation)
                    .addComponent(cmb_shelfLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_shelfStatus)
                    .addComponent(cmb_shelfStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_addShelf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout pnl_shelfToolbarLayout = new javax.swing.GroupLayout(pnl_shelfToolbar);
        pnl_shelfToolbar.setLayout(pnl_shelfToolbarLayout);
        pnl_shelfToolbarLayout.setHorizontalGroup(
            pnl_shelfToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfToolbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_shelfSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_shelfSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_shelfFilters, javax.swing.GroupLayout.DEFAULT_SIZE, 506, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_shelfToolbarLayout.setVerticalGroup(
            pnl_shelfToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfToolbarLayout.createSequentialGroup()
                .addGroup(pnl_shelfToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_shelfToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_shelfSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_shelfSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnl_shelfFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        scr_shelf.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        tbl_shelf.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));
        tbl_shelf.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Shelf ID", "Location (Aisle no. + Position)", "Product Code", "Quantity", "Capacity", "Status", "Last Restocked", "", ""
            }
        ));
        tbl_shelf.getTableHeader().setReorderingAllowed(false);
        scr_shelf.setViewportView(tbl_shelf);
        if (tbl_shelf.getColumnModel().getColumnCount() > 0) {
            tbl_shelf.getColumnModel().getColumn(7).setMinWidth(40);
            tbl_shelf.getColumnModel().getColumn(7).setPreferredWidth(40);
            tbl_shelf.getColumnModel().getColumn(7).setMaxWidth(40);
            tbl_shelf.getColumnModel().getColumn(8).setMinWidth(40);
            tbl_shelf.getColumnModel().getColumn(8).setPreferredWidth(40);
            tbl_shelf.getColumnModel().getColumn(8).setMaxWidth(40);

        }

        javax.swing.GroupLayout pnl_shelfLayout = new javax.swing.GroupLayout(pnl_shelf);
        pnl_shelf.setLayout(pnl_shelfLayout);
        pnl_shelfLayout.setHorizontalGroup(
            pnl_shelfLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scr_shelf)
            .addComponent(pnl_shelfToolbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnl_shelfHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_shelfLayout.setVerticalGroup(
            pnl_shelfLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_shelfHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_shelfToolbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scr_shelf, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_shelfTabLayout = new javax.swing.GroupLayout(pnl_shelfTab);
        pnl_shelfTab.setLayout(pnl_shelfTabLayout);
        pnl_shelfTabLayout.setHorizontalGroup(
            pnl_shelfTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfTabLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pnl_shelf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pnl_shelfTabLayout.setVerticalGroup(
            pnl_shelfTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_shelfTabLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_shelf, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        tabs_main.addTab("Shelf", pnl_shelfTab);

        pnl_inventoryTab.setBackground(new java.awt.Color(245, 247, 251));
        pnl_inventoryTab.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N

        pnl_inventory.setBackground(new java.awt.Color(245, 247, 251));
        pnl_inventory.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        pnl_inventory.setPreferredSize(new java.awt.Dimension(874, 452));

        pnl_inventoryHeader.setBackground(new java.awt.Color(245, 247, 251));
        pnl_inventoryHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_inventoryHeader.setRequestFocusEnabled(false);

        lbl_inventoryTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_inventoryTitle.setText("Inventory Management");

        lbl_inventorySubtitle.setForeground(new java.awt.Color(102, 102, 102));
        lbl_inventorySubtitle.setText("Track stock quantities, locations, suppliers, expiration and restock dates");

        btn_generateInventoryStatusReport.setBackground(new java.awt.Color(3, 148, 130));
        btn_generateInventoryStatusReport.setForeground(new java.awt.Color(255, 255, 255));
        btn_generateInventoryStatusReport.setText("Status Report");
        btn_generateInventoryStatusReport.setPreferredSize(new java.awt.Dimension(110, 25));

        btn_generateProductExpirationReport.setBackground(new java.awt.Color(3, 148, 130));
        btn_generateProductExpirationReport.setForeground(new java.awt.Color(255, 255, 255));
        btn_generateProductExpirationReport.setText("Expiration Report");
        btn_generateProductExpirationReport.setPreferredSize(new java.awt.Dimension(110, 25));

        btn_generateDiscontinuedReport.setBackground(new java.awt.Color(3, 148, 130));
        btn_generateDiscontinuedReport.setForeground(new java.awt.Color(255, 255, 255));
        btn_generateDiscontinuedReport.setText("Discontinued Report");
        btn_generateDiscontinuedReport.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_inventoryHeaderLayout = new javax.swing.GroupLayout(pnl_inventoryHeader);
        pnl_inventoryHeader.setLayout(pnl_inventoryHeaderLayout);
                pnl_inventoryHeaderLayout.setHorizontalGroup(
            pnl_inventoryHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryHeaderLayout.createSequentialGroup()
                .addGroup(pnl_inventoryHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_inventoryTitle)
                    .addComponent(lbl_inventorySubtitle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_generateInventoryStatusReport, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_generateProductExpirationReport, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_generateDiscontinuedReport, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_inventoryHeaderLayout.setVerticalGroup(
            pnl_inventoryHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryHeaderLayout.createSequentialGroup()
                .addComponent(lbl_inventoryTitle)
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(lbl_inventorySubtitle))
            .addGroup(pnl_inventoryHeaderLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(pnl_inventoryHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING) // <-- changed from Alignment.BASELINE
                    .addComponent(btn_generateInventoryStatusReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_generateProductExpirationReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_generateDiscontinuedReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pnl_inventoryToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnl_inventoryToolbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        lbl_inventorySearch.setBackground(new java.awt.Color(255, 255, 255));
        lbl_inventorySearch.setText("Search");
        lbl_inventorySearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 10));

        txt_inventorySearch.putClientProperty("JTextField.placeholderText", "inventory ID or product code...");
        txt_inventorySearch.setPreferredSize(new java.awt.Dimension(65, 22));
        txt_inventorySearch.addActionListener(this::txt_inventorySearchActionPerformed);

        pnl_inventoryFilters.setBackground(new java.awt.Color(255, 255, 255));
        pnl_inventoryFilters.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_inventoryFilters.setPreferredSize(new java.awt.Dimension(500, 22));

        lbl_inventoryLocation.setText("Location:");

        lbl_inventoryRestock.setText("Restock Date:");

        cmb_inventoryLocation.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Warehouse A", "Warehouse B", "Storage Room", "Cold Storage" }));
        cmb_inventoryLocation.setPreferredSize(new java.awt.Dimension(110, 20));
        cmb_inventoryLocation.addActionListener(this::cmb_inventoryLocationActionPerformed);

        cmb_inventoryRestockMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December" }));
        cmb_inventoryRestockMonth.setPreferredSize(new java.awt.Dimension(105, 20));
        cmb_inventoryRestockMonth.addActionListener(this::cmb_inventoryRestockMonthActionPerformed);

        btn_addInventory.setBackground(new java.awt.Color(3, 148, 130));
        btn_addInventory.setForeground(new java.awt.Color(255, 255, 255));
        btn_addInventory.setText("+ Add Inv");
        btn_addInventory.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_inventoryFiltersLayout = new javax.swing.GroupLayout(pnl_inventoryFilters);
        pnl_inventoryFilters.setLayout(pnl_inventoryFiltersLayout);
        pnl_inventoryFiltersLayout.setHorizontalGroup(
            pnl_inventoryFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_inventoryLocation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_inventoryLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_inventoryRestock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_inventoryRestockMonth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addComponent(btn_addInventory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_inventoryFiltersLayout.setVerticalGroup(
            pnl_inventoryFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_inventoryFiltersLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(pnl_inventoryFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_inventoryLocation)
                    .addComponent(cmb_inventoryLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_inventoryRestock)
                    .addComponent(cmb_inventoryRestockMonth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_addInventory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout pnl_inventoryToolbarLayout = new javax.swing.GroupLayout(pnl_inventoryToolbar);
        pnl_inventoryToolbar.setLayout(pnl_inventoryToolbarLayout);
        pnl_inventoryToolbarLayout.setHorizontalGroup(
            pnl_inventoryToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryToolbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_inventorySearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_inventorySearch, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_inventoryFilters, javax.swing.GroupLayout.DEFAULT_SIZE, 506, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_inventoryToolbarLayout.setVerticalGroup(
            pnl_inventoryToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryToolbarLayout.createSequentialGroup()
                .addGroup(pnl_inventoryToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_inventoryToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_inventorySearch, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_inventorySearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnl_inventoryFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        scr_inventory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        tbl_inventory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));
        tbl_inventory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Inventory ID", "Product Code", "Supplier ID", "Shelf ID", "Quantity", "Location", "Expiration Date", "Restock Date", "", ""
            }
        ));
        tbl_inventory.getTableHeader().setReorderingAllowed(false);
        scr_inventory.setViewportView(tbl_inventory);
        if (tbl_inventory.getColumnModel().getColumnCount() > 0) {
            tbl_inventory.getColumnModel().getColumn(8).setMinWidth(40);
            tbl_inventory.getColumnModel().getColumn(8).setPreferredWidth(40);
            tbl_inventory.getColumnModel().getColumn(8).setMaxWidth(40);
            tbl_inventory.getColumnModel().getColumn(9).setMinWidth(40);
            tbl_inventory.getColumnModel().getColumn(9).setPreferredWidth(40);
            tbl_inventory.getColumnModel().getColumn(9).setMaxWidth(40);
        }

        javax.swing.GroupLayout pnl_inventoryLayout = new javax.swing.GroupLayout(pnl_inventory);
        pnl_inventory.setLayout(pnl_inventoryLayout);
        pnl_inventoryLayout.setHorizontalGroup(
            pnl_inventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scr_inventory)
            .addComponent(pnl_inventoryToolbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnl_inventoryHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_inventoryLayout.setVerticalGroup(
            pnl_inventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_inventoryHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_inventoryToolbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scr_inventory, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_inventoryTabLayout = new javax.swing.GroupLayout(pnl_inventoryTab);
        pnl_inventoryTab.setLayout(pnl_inventoryTabLayout);
        pnl_inventoryTabLayout.setHorizontalGroup(
            pnl_inventoryTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryTabLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pnl_inventory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pnl_inventoryTabLayout.setVerticalGroup(
            pnl_inventoryTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_inventoryTabLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_inventory, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        tabs_main.addTab("Inventory", pnl_inventoryTab);

        pnl_supplierTab.setBackground(new java.awt.Color(245, 247, 251));
        pnl_supplierTab.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N

        pnl_supplier.setBackground(new java.awt.Color(245, 247, 251));
        pnl_supplier.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        pnl_supplier.setPreferredSize(new java.awt.Dimension(874, 452));

        pnl_supplierHeader.setBackground(new java.awt.Color(245, 247, 251));
        pnl_supplierHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_supplierHeader.setRequestFocusEnabled(false);

        lbl_supplierTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_supplierTitle.setText("Supplier Management");

        lbl_supplierSubtitle.setForeground(new java.awt.Color(102, 102, 102));
        lbl_supplierSubtitle.setText("Manage supplier records, including contact numbers, email addresses, business addresses, and active status");

        javax.swing.GroupLayout pnl_supplierHeaderLayout = new javax.swing.GroupLayout(pnl_supplierHeader);
        pnl_supplierHeader.setLayout(pnl_supplierHeaderLayout);
        pnl_supplierHeaderLayout.setHorizontalGroup(
            pnl_supplierHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierHeaderLayout.createSequentialGroup()
                .addGroup(pnl_supplierHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_supplierTitle)
                    .addComponent(lbl_supplierSubtitle))
                .addContainerGap())
        );
        pnl_supplierHeaderLayout.setVerticalGroup(
            pnl_supplierHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierHeaderLayout.createSequentialGroup()
                .addComponent(lbl_supplierTitle)
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(lbl_supplierSubtitle))
        );

        pnl_supplierToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnl_supplierToolbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        lbl_supplierSearch.setBackground(new java.awt.Color(255, 255, 255));
        lbl_supplierSearch.setText("Search");
        lbl_supplierSearch.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 10));

        txt_supplierSearch.putClientProperty("JTextField.placeholderText", "supplier ID or supplier name...");
        txt_supplierSearch.setPreferredSize(new java.awt.Dimension(65, 22));
        txt_supplierSearch.addActionListener(this::txt_supplierSearchActionPerformed);

        pnl_supplierFilters.setBackground(new java.awt.Color(255, 255, 255));
        pnl_supplierFilters.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnl_supplierFilters.setPreferredSize(new java.awt.Dimension(500, 22));

        lbl_supplierAddress.setText("Address:");

        cmb_supplierAddress.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Manila", "Quezon City", "Makati", "Pasig", "Taguig" }));
        cmb_supplierAddress.setPreferredSize(new java.awt.Dimension(110, 20));
        cmb_supplierAddress.addActionListener(this::cmb_supplierAddressActionPerformed);

        lbl_supplierStatus.setText("Status:");

        cmb_supplierStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Active", "Inactive"}));
        cmb_supplierStatus.setPreferredSize(new java.awt.Dimension(105, 20));
        cmb_supplierStatus.addActionListener(this::cmb_supplierStatusActionPerformed);

        btn_addSupplier.setBackground(new java.awt.Color(3, 148, 130));
        btn_addSupplier.setForeground(new java.awt.Color(255, 255, 255));
        btn_addSupplier.setText("+ Add Supplier");
        btn_addSupplier.setPreferredSize(new java.awt.Dimension(110, 25));

        javax.swing.GroupLayout pnl_supplierFiltersLayout = new javax.swing.GroupLayout(pnl_supplierFilters);
        pnl_supplierFilters.setLayout(pnl_supplierFiltersLayout);
        pnl_supplierFiltersLayout.setHorizontalGroup(
            pnl_supplierFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_supplierAddress)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_supplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_supplierStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmb_supplierStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 57, Short.MAX_VALUE)
                .addComponent(btn_addSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_supplierFiltersLayout.setVerticalGroup(
            pnl_supplierFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_supplierFiltersLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(pnl_supplierFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_supplierAddress)
                    .addComponent(cmb_supplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_supplierStatus)
                    .addComponent(cmb_supplierStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_addSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout pnl_supplierToolbarLayout = new javax.swing.GroupLayout(pnl_supplierToolbar);
        pnl_supplierToolbar.setLayout(pnl_supplierToolbarLayout);
        pnl_supplierToolbarLayout.setHorizontalGroup(
            pnl_supplierToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierToolbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_supplierSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_supplierSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_supplierFilters, javax.swing.GroupLayout.DEFAULT_SIZE, 506, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_supplierToolbarLayout.setVerticalGroup(
            pnl_supplierToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierToolbarLayout.createSequentialGroup()
                .addGroup(pnl_supplierToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_supplierToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_supplierSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_supplierSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnl_supplierFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        scr_supplier.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));

        tbl_supplier.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 236, 239)));
        tbl_supplier.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Supplier ID", "Name", "Contact Number", "Email", "Address", "Status", "", ""
            }
        ));
        tbl_supplier.getTableHeader().setReorderingAllowed(false);
        scr_supplier.setViewportView(tbl_supplier);
        if (tbl_supplier.getColumnModel().getColumnCount() > 0) {
            tbl_supplier.getColumnModel().getColumn(6).setMinWidth(40);
            tbl_supplier.getColumnModel().getColumn(6).setPreferredWidth(40);
            tbl_supplier.getColumnModel().getColumn(6).setMaxWidth(40);
            tbl_supplier.getColumnModel().getColumn(7).setMinWidth(40);
            tbl_supplier.getColumnModel().getColumn(7).setPreferredWidth(40);
            tbl_supplier.getColumnModel().getColumn(7).setMaxWidth(40);
        }

        javax.swing.GroupLayout pnl_supplierLayout = new javax.swing.GroupLayout(pnl_supplier);
        pnl_supplier.setLayout(pnl_supplierLayout);
        pnl_supplierLayout.setHorizontalGroup(
            pnl_supplierLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scr_supplier)
            .addComponent(pnl_supplierToolbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnl_supplierHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_supplierLayout.setVerticalGroup(
            pnl_supplierLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_supplierHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_supplierToolbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scr_supplier, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_supplierTabLayout = new javax.swing.GroupLayout(pnl_supplierTab);
        pnl_supplierTab.setLayout(pnl_supplierTabLayout);
        pnl_supplierTabLayout.setHorizontalGroup(
            pnl_supplierTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierTabLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pnl_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pnl_supplierTabLayout.setVerticalGroup(
            pnl_supplierTabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_supplierTabLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        tabs_main.addTab("Supplier", pnl_supplierTab);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(tabs_main, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabs_main))
        );

        pack();
    }// </editor-fold>                        

    private void txt_productSearchActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        // TODO add your handling code here:
    }                                                 

    private void cmb_productCategoryActionPerformed(java.awt.event.ActionEvent evt) {                                                    
        // TODO add your handling code here:
    }                                                   

    private void cmb_productStatusActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        // TODO add your handling code here:
    }                                                 

    private void cmb_shelfLocationActionPerformed(java.awt.event.ActionEvent evt) {                                                  
        // TODO add your handling code here:
    }                                                 

    private void cmb_shelfStatusActionPerformed(java.awt.event.ActionEvent evt) {                                                
        // TODO add your handling code here:
    }                                               

    private void txt_shelfSearchActionPerformed(java.awt.event.ActionEvent evt) {                                                
        // TODO add your handling code here:
    }                                               

    private void cmb_inventoryLocationActionPerformed(java.awt.event.ActionEvent evt) {                                                      
        // TODO add your handling code here:
    }                                                     

    private void cmb_inventoryRestockMonthActionPerformed(java.awt.event.ActionEvent evt) {                                                          
        // TODO add your handling code here:
    }                                                         

    private void txt_inventorySearchActionPerformed(java.awt.event.ActionEvent evt) {                                                    
        // TODO add your handling code here:
    }                                                   

    private void cmb_supplierAddressActionPerformed(java.awt.event.ActionEvent evt) {                                                    
        // TODO add your handling code here:
    }                                                   

    private void cmb_supplierStatusActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        // TODO add your handling code here:
    }                                                  

    private void txt_supplierSearchActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        // TODO add your handling code here:
    }                                                  

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainView().setVisible(true));
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btn_addInventory;
    private javax.swing.JButton btn_addShelf;
    private javax.swing.JButton btn_addSupplier;
    private javax.swing.JButton btn_generateShelfReport;
    private javax.swing.JButton btn_generateInventoryStatusReport;
    private javax.swing.JButton btn_generateProductExpirationReport;
    private javax.swing.JButton btn_generateDiscontinuedReport;
    private javax.swing.JComboBox<String> cmb_inventoryLocation;
    private javax.swing.JComboBox<String> cmb_inventoryRestockMonth;
    private javax.swing.JComboBox<String> cmb_productCategory;
    private javax.swing.JComboBox<String> cmb_productStatus;
    private javax.swing.JComboBox<String> cmb_shelfLocation;
    private javax.swing.JComboBox<String> cmb_shelfStatus;
    private javax.swing.JComboBox<String> cmb_supplierAddress;
    private javax.swing.JComboBox<String> cmb_supplierStatus;
    private javax.swing.JButton btn_addProduct;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel lbl_inventoryLocation;
    private javax.swing.JLabel lbl_inventoryRestock;
    private javax.swing.JLabel lbl_inventorySearch;
    private javax.swing.JLabel lbl_inventorySubtitle;
    private javax.swing.JLabel lbl_inventoryTitle;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_productCategory;
    private javax.swing.JLabel lbl_productSearch;
    private javax.swing.JLabel lbl_productStatus;
    private javax.swing.JLabel lbl_productSubtitle;
    private javax.swing.JLabel lbl_productTitle;
    private javax.swing.JLabel lbl_shelfLocation;
    private javax.swing.JLabel lbl_shelfSearch;
    private javax.swing.JLabel lbl_shelfStatus;
    private javax.swing.JLabel lbl_shelfSubtitle;
    private javax.swing.JLabel lbl_shelfTitle;
    private javax.swing.JLabel lbl_supplierAddress;
    private javax.swing.JLabel lbl_supplierSearch;
    private javax.swing.JLabel lbl_supplierStatus;
    private javax.swing.JLabel lbl_supplierSubtitle;
    private javax.swing.JLabel lbl_supplierTitle;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_inventory;
    private javax.swing.JPanel pnl_inventoryFilters;
    private javax.swing.JPanel pnl_inventoryHeader;
    private javax.swing.JPanel pnl_inventoryTab;
    private javax.swing.JPanel pnl_inventoryToolbar;
    private javax.swing.JPanel pnl_product;
    private javax.swing.JPanel pnl_productFilters;
    private javax.swing.JPanel pnl_productHeader;
    private javax.swing.JPanel pnl_productTab;
    private javax.swing.JPanel pnl_productToolbar;
    private javax.swing.JPanel pnl_shelf;
    private javax.swing.JPanel pnl_shelfFilters;
    private javax.swing.JPanel pnl_shelfHeader;
    private javax.swing.JPanel pnl_shelfTab;
    private javax.swing.JPanel pnl_shelfToolbar;
    private javax.swing.JPanel pnl_supplier;
    private javax.swing.JPanel pnl_supplierFilters;
    private javax.swing.JPanel pnl_supplierHeader;
    private javax.swing.JPanel pnl_supplierTab;
    private javax.swing.JPanel pnl_supplierToolbar;
    private javax.swing.JScrollPane scr_inventory;
    private javax.swing.JScrollPane scr_product;
    private javax.swing.JScrollPane scr_shelf;
    private javax.swing.JScrollPane scr_supplier;
    private javax.swing.JTabbedPane tabs_main;
    private javax.swing.JTable tbl_inventory;
    private javax.swing.JTable tbl_product;
    private javax.swing.JTable tbl_shelf;
    private javax.swing.JTable tbl_supplier;
    private javax.swing.JTextField txt_inventorySearch;
    private javax.swing.JTextField txt_productSearch;
    private javax.swing.JTextField txt_shelfSearch;
    private javax.swing.JTextField txt_supplierSearch;
    // End of variables declaration                   
}



// FOR GROUPMATES: for your tab, add these methods outside the generated code:
// setXxxRowData(List<Object[]> rowData): clears the table and adds the rows
// getXxxRow(int row): returns all values of one row
// getters for your search box and filter dropdowns
// setFilterXxxListener, setAddXxxListener, setEditXxxListener, setDeleteXxxListener
// EditButtonColumn.install(...) needs the column index of your pencil and trash columns.
// Dont change the inside of the premade GUI ng netbeans unless you have to really
