package Model.product;

public class Product {
    private int productCode;
    private String productName;
    private String productCategory;
    private String description;
    private double unitPrice;
    private boolean discontinued;

    public Product(int productCode, String productName, String productCategory, String description, double unitPrice, boolean discontinued) {
        this.productCode = productCode;
        this.productName = productName;
        this.productCategory = productCategory;
        this.description = description;
        this.unitPrice = unitPrice;
        this.discontinued = discontinued;
    }

    public int getProductCode() { 
        return productCode;
    }

    public String getProductName() { 
        return productName;
    }

    public String getProductCategory() { 
        return productCategory;
    }

    public String getDescription() { 
        return description;
    }

    public double getUnitPrice() { 
        return unitPrice;
    }

    public boolean isDiscontinued() { 
        return discontinued;
    }
}



// FOR GROUPMATES: make your own model class like this one.
// Needs: private fields, a constructor with all fields, and a getter for each field
// (use isXxx() for booleans). Java names are camelCase, e.g. unitPrice and then SQL are with a _ so parang camel_case I sent the db schema for naming convention naman sa repo