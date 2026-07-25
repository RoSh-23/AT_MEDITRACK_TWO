package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.Interface.PaymentStrategy;

public class UPIPayment implements PaymentStrategy{
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(Double amount) {
        System.out.println("  [UPI] Paid Rs." + amount
                    + " using UPI with ending in Id " + upiId.substring(upiId.length() - 4));
    }
}
