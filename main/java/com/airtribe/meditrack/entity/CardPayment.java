package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.Interface.PaymentStrategy;

public class CardPayment implements PaymentStrategy{

    private String cardNumber;

    public CardPayment(String cardString) {
        this.cardNumber = cardString;
    }

    @Override
    public void pay(Double amount) {
        System.out.println("  [Credit Card] Paid Rs." + amount
                    + " using card ending in " + cardNumber.substring(cardNumber.length() - 4));       
    }
}
