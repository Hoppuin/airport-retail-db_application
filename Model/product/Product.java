package Model.product;

public class Product {
    private int productCode;
    private String name;
    private String category;
    private String description;
    private double price;
    private boolean discontinued;

    public Product(int productCode, String name, String category, String description, double price, boolean discontinued) {
        this.productCode = productCode;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.discontinued = discontinued;
    }

    public int getProductCode() { 
        return productCode;
    }

    public String getName() { 
        return name;
    }

    public String getCategory() { 
        return category;
    }

    public String getDescription() { 
        return description;
    }

    public double getPrice() { 
        return price;
    }

    public boolean isDiscontinued() { 
        return discontinued;
    }
}