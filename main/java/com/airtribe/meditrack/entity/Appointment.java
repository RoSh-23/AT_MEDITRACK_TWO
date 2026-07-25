package main.java.com.airtribe.meditrack.entity;

import java.time.LocalDateTime;

import main.java.com.airtribe.meditrack.util.IdGenerator;
import main.java.com.airtribe.meditrack.Enums.*;

public class Appointment {
    private String id;
    private LocalDateTime appointmentStartDateTime;
    private LocalDateTime appointmentEndDateTime;
    private Doctor doctor;
    private Patient patient;
    private Bill bill;
    private AppointmentStatus status;
    

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public Appointment(Doctor doctor, Patient patient, LocalDateTime asdt, LocalDateTime aedt) {
        this.id = IdGenerator.getInstance().getNextId(IdType.APPOINTMENT);
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentStartDateTime = asdt;
        this.appointmentEndDateTime = aedt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getAppointmentStartDateTime() {
        return appointmentStartDateTime;
    }

    public void setAppointmentStartDateTime(LocalDateTime appointmentStartDateTime) {
        this.appointmentStartDateTime = appointmentStartDateTime;
    }

    public LocalDateTime getAppointmentEndDateTime() {
        return appointmentEndDateTime;
    }

    public void setAppointmentEndDateTime(LocalDateTime appointmentEndDateTime) {
        this.appointmentEndDateTime = appointmentEndDateTime;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
