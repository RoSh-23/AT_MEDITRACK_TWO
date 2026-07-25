package main.java.com.airtribe.meditrack.entity;

public abstract class BillItem {
    private final String itemDescription;
    
    public BillItem(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public abstract double calculateItemCost();
}
