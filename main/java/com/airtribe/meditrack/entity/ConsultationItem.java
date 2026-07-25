package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.constants.Constants;

public class ConsultationItem extends BillItem {

    private double consultatonFee = 500; 

    public ConsultationItem(String itemDescription) {
        super(itemDescription);
    }

    public double getConsultatonFee() {
        return consultatonFee;
    }

    public void setConsultatonFee(double consultatonFee) {
        this.consultatonFee = consultatonFee;
    }
    
    @Override
    public double calculateItemCost() {
        Double tax = (this.consultatonFee * Constants.CONSULTATION_TAX) / 100; 
        Double cost = this.consultatonFee + tax;
        return cost;
    }
}
