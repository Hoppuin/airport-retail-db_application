package Model.supplier;

public class Supplier 
{
    private int supplierId;
    private String supplierName;
    private String contactNumber;
    private String email;
    private String address;
    private SupplierStatus status;

    public Supplier(int supplierId, String supplierName, String contactNumber, String email, String address, SupplierStatus status) 
    {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contactNumber = contactNumber;
        this.email = email;
        this.address = address;
        this.status = status;
    }

    public int getSupplierId() 
    {
        return this.supplierId;
    }

    public String getSupplierName() 
    {
        return this.supplierName;
    }

    public String getContactNumber() 
    {
        return this.contactNumber;
    }

    public String getEmail() 
    {
        return this.email;
    }

    public String getAddress() 
    {
        return this.address;
    }

    public SupplierStatus getStatus() 
    {
        return this.status;
    }
}
