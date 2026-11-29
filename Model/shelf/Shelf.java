package Model.shelf;

import java.sql.Date;

public class Shelf 
{

    private int shelfId;
    private int aisleNo;
    private String position;
    private int quantityOnShelf;
    private int capacity;
    private ShelfStatus status;
    private Date lastRestockedDate;

    public Shelf(int shelfId, int aisleNo, String position, int quantityOnShelf, int capacity, ShelfStatus status, Date lastRestockedDate) 
   {
        this.shelfId = shelfId;
        this.aisleNo = aisleNo;
        this.position = position;
        this.quantityOnShelf = quantityOnShelf;
        this.capacity = capacity;
        this.status = status;
        this.lastRestockedDate = lastRestockedDate;
    }

    public int getShelfId() 
    {
        return this.shelfId;
    }

    public int getAisleNo() 
    {
        return this.aisleNo;
    }

    public String getPosition() 
   {
        return this.position;
    }

    public int getQuantityOnShelf() 
    {
        return this.quantityOnShelf;
    }

    public int getCapacity() 
    {
        return this.capacity;
    }

    public ShelfStatus getStatus() 
    {
        return this.status;
    }

    public Date getLastRestockedDate() 
    {
        return this.lastRestockedDate;
    }
}
