package main.java.com.airtribe.meditrack.service;

import main.java.com.airtribe.meditrack.Enums.*;
import main.java.com.airtribe.meditrack.entity.Patient;
import main.java.com.airtribe.meditrack.datastore.PatientStore;

import java.util.List;


public class PatientService {

    private final PatientStore patientStore;

    public PatientService(PatientStore patientStore) {
        this.patientStore = patientStore;
    }

    /*
     * ==========================
     * CRUD OPERATIONS
     * ==========================
     */

    public void registerPatient(Patient patient) {
        patientStore.add(patient);
    }

    public Patient getPatientById(String patientId) {
        return patientStore.findById(patientId);
    }

    public List<Patient> getAllPatients() {
        return patientStore.getAll();
    }

    public void removePatient(String patientId) {

        Patient patient = patientStore.findById(patientId);

        if (patient != null) {
            patientStore.remove(patient);
        }
    }

    /*
     * ==========================
     * SEARCHING
     * ==========================
     */

    public List<Patient> searchByName(String name) {

        return patientStore.search(patient ->
                patient.getFirstName()
                        .toLowerCase()
                        .contains(name.toLowerCase()));
    }

    public List<Patient> searchByBloodGroup(BloodGroup bloodGroup) {

        return patientStore.search(patient ->
                patient.getBloodGroup() == bloodGroup);
    }

    /*
     * ==========================
     * ANALYTICS
     * ==========================
     */

    public long getTotalPatients() {

        return patientStore.getAll()

                .stream()

                .count();
    }


    public double getAverageHeight() {

        return patientStore.getAll()

                .stream()

                .mapToDouble(Patient::getHeightInCms)

                .average()

                .orElse(0);
    }

    public double getAverageWeight() {

        return patientStore.getAll()

                .stream()

                .mapToDouble(Patient::getWeightInKgs)

                .average()

                .orElse(0);
    }

}