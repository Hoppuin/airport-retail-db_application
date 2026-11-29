package Model.supplier;

public class Supplier
{
    private int supplier_id;
    private String supplier_name;
    private String contact_number;
    private String email;
    private String address;
    private SupplierStatus status;

    public Supplier(int supplier_id, String supplier_name, String contact_number, String email, String address, SupplierStatus status)
    {
        this.supplier_id = supplier_id;
        this.supplier_name = supplier_name;
        this.contact_number = contact_number;
        this.email = email;
        this.address = address;
        this.status = status;
    }

    public int getSupplierId()
    {
        return this.supplier_id;
    }

    public String getSupplierName()
    {
        return this.supplier_name;
    }

    public String getContactNumber()
    {
        return this.contact_number;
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
