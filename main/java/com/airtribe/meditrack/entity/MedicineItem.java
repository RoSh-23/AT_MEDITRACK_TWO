package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.constants.Constants;

public class MedicineItem extends BillItem{
    private final String medicineName;
    private final double unitPrice;
    private final int quantity;

    public MedicineItem(String itemDescription, String medicineName, double unitPrice, int quantity) {
        super(itemDescription);
        this.medicineName = medicineName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public double calculateItemCost() {
        Double tax = (unitPrice * Constants.MEDICINE_TAX) / 100.0;
        return (unitPrice + tax) * quantity;
    }
}