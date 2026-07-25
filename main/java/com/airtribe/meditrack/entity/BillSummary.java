package main.java.com.airtribe.meditrack.entity;

public class BillSummary {
    private final String appointmentId;
    private final Double amount;

    BillSummary(String appointmentId, Double amount) {
        this.appointmentId = appointmentId;
        this.amount = amount;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Double getAmount() {
        return amount;
    }
}
