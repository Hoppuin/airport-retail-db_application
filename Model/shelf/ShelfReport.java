package Model.shelf;

public class ShelfReport {
    private String aisleNo;
    private String position;
    private int capacity;
    private String productName;
    private String productCategory;
    private int quantityOnShelf;

    public ShelfReport(String aisleNo, String position, int capacity, String productName, String productCategory, int quantityOnShelf) {
        this.aisleNo = aisleNo;
        this.position = position;
        this.capacity = capacity;
        this.productName = productName;
        this.productCategory = productCategory;
        this.quantityOnShelf = quantityOnShelf;
    }

    public String getLocation() { 
        return aisleNo + "-" + position;
    }

    public int getCapacity() { 
        return capacity;
    }

    public String getProductName() { 
        return productName;
    }

    public String getProductCategory() { 
        return productCategory;
    }

    public int getQuantityOnShelf() { 
        return quantityOnShelf;
    }

    public double getPercentFilled() { 
        return capacity == 0 ? 0 : quantityOnShelf * 100.0 / capacity;
    }

    // below 20% = needs restocking
    public boolean needsRestock() { 
        return quantityOnShelf * 100 < capacity * ShelfStatus.LOW_THRESHOLD_PERCENT;
    }

    // capacity - quantity on the shelf
    public int getQuantityNeeded() { 
        return capacity - quantityOnShelf;
    }
}