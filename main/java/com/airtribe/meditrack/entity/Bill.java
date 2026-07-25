package main.java.com.airtribe.meditrack.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import main.java.com.airtribe.meditrack.Interface.PaymentStrategy;

public class Bill {
    private String id;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private LocalDateTime paymentDate;
    private LocalDateTime generationDateTime;
    private String appointmentId;
    private double totalAmount = 0;
    private final List<BillItem> billItems =
        new ArrayList<>();
    private PaymentStrategy paymentStrategy;

    public Bill(String appointmentId) {
        this.generationDateTime = java.time.LocalDateTime.now();
        this.appointmentId = appointmentId;
    } 

    public void addBillItem(BillItem item) {
        this.billItems.add(item);
    }

    public double calculateTotal() {
        return billItems.stream()
                .mapToDouble(BillItem::calculateItemCost)
                .sum();
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public LocalDateTime getGenerationDateTime() {
        return generationDateTime;
    }

    public void setGenerationDateTime(LocalDateTime generationDateTime) {
        this.generationDateTime = generationDateTime;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void payBill() {
        if (paymentStrategy == null) {
            System.out.println("  [Cart] No payment method set!");
            return;
        }
        paymentStrategy.pay(totalAmount);
        paymentDate = LocalDateTime.now();
    }
}
