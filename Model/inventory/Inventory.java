package Model.inventory;

import java.time.LocalDate;

public class Inventory {
    private int inventoryId;
    private int productCode;
    private int supplierId;
    private int shelfId;
    private int quantity;
    private String inventoryLocation;
    private LocalDate expirationDate;
    private LocalDate restockDate;

    public Inventory(int inventoryId, int productCode, int supplierId, int shelfId, int quantity,
                     String inventoryLocation, LocalDate expirationDate, LocalDate restockDate) {
        this.inventoryId = inventoryId;
        this.productCode = productCode;
        this.supplierId = supplierId;
        this.shelfId = shelfId;
        this.quantity = quantity;
        this.inventoryLocation = inventoryLocation;
        this.expirationDate = expirationDate;
        this.restockDate = restockDate;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public int getProductCode() {
        return productCode;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public int getShelfId() {
        return shelfId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getInventoryLocation() {
        return inventoryLocation;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public LocalDate getRestockDate() {
        return restockDate;
    }
}