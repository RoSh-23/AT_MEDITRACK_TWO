package main.java.com.airtribe.meditrack.service;

import main.java.com.airtribe.meditrack.entity.*;
import main.java.com.airtribe.meditrack.datastore.AppointmentStore;
import main.java.com.airtribe.meditrack.Enums.AppointmentStatus;
import main.java.com.airtribe.meditrack.util.AppointmentValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AppointmentService {

    private final AppointmentStore appointmentStore;

    public AppointmentService(AppointmentStore appointmentStore) {
        this.appointmentStore = appointmentStore;
    }

    /*
     * ==========================
     * CRUD OPERATIONS
     * ==========================
     */

    public void bookAppointment(Appointment appointment) {
        if(AppointmentValidator.getInstance().isAppointmentValid(appointment)) {
            appointmentStore.add(appointment);  
        }
    }

    public Appointment getAppointmentById(String appointmentId) {
        return appointmentStore.findById(appointmentId);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }

    public void cancelAppointment(String appointmentId) {

        Appointment appointment =
                appointmentStore.findById(appointmentId);

        if (appointment != null) {
            appointment.setStatus(AppointmentStatus.CANCELLED);
        }
    }

    /*
     * ==========================
     * SEARCHING
     * ==========================
     */

    public List<Appointment> searchByDoctor(Doctor doctor) {

        return appointmentStore.search(a ->
                a.getDoctor().equals(doctor));
    }

    public List<Appointment> searchByPatient(Patient patient) {

        return appointmentStore.search(a ->
                a.getPatient().equals(patient));
    }

    public List<Appointment> searchByStatus(
            AppointmentStatus status) {

        return appointmentStore.search(a ->
                a.getStatus() == status);
    }

    public List<Appointment> searchByDate(
            LocalDate date) {

        return appointmentStore.search(a ->
                a.getAppointmentStartDateTime()
                        .toLocalDate()
                        .equals(date));
    }

    

    public List<Appointment> completedAppointments() {

        return appointmentStore.search(a ->
                a.getStatus() ==
                        AppointmentStatus.COMPLETED);
    }

    /*
     * ==========================
     * ANALYTICS
     * ==========================
     */

    public long totalAppointments() {

        return appointmentStore.getAll()

                .stream()

                .count();
    }

    public long totalCompletedAppointments() {

        return appointmentStore.getAll()

                .stream()

                .filter(a ->
                        a.getStatus() ==
                                AppointmentStatus.COMPLETED)

                .count();
    }

    public long totalCancelledAppointments() {

        return appointmentStore.getAll()

                .stream()

                .filter(a ->
                        a.getStatus() ==
                                AppointmentStatus.CANCELLED)

                .count();
    }

    /*
     * Appointments per doctor
     */

    public Map<Doctor, Long> appointmentsPerDoctor() {

        return appointmentStore.getAll()

                .stream()

                .collect(Collectors.groupingBy(

                        Appointment::getDoctor,

                        Collectors.counting()

                ));
    }

    /*
     * Appointments per patient
     */

    public Map<Patient, Long> appointmentsPerPatient() {

        return appointmentStore.getAll()

                .stream()

                .collect(Collectors.groupingBy(

                        Appointment::getPatient,

                        Collectors.counting()

                ));
    }
}