package main.java.com.airtribe.meditrack.service;

import main.java.com.airtribe.meditrack.datastore.*;
import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.Enums.DoctorSpecialisation;
import java.util.*;

public class DoctorService {

    private final DoctorStore doctorStore;

    public DoctorService(DoctorStore doctorStore) {
        this.doctorStore = doctorStore;
    }

    /*
     * CRUD OPERATIONS
     */

    public void registerDoctor(Doctor doctor) {
        doctorStore.add(doctor);
    }

    public Doctor getDoctorById(String doctorId) {
        return doctorStore.findById(doctorId);
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll();
    }

    public void removeDoctor(String doctorId) {

        Doctor doctor = doctorStore.findById(doctorId);

        if (doctor != null) {
            doctorStore.remove(doctor);
        }
    }

    /*
     * SEARCHING
     */

    public List<Doctor> searchByName(String name) {

        return doctorStore.search(doctor ->
                doctor.getFirstName()
                        .toLowerCase()
                        .contains(name.toLowerCase()));
    }

    public List<Doctor> searchBySpecialization(DoctorSpecialisation specialization) {

        return doctorStore.search(doctor ->
                doctor.getSpecialisation() == specialization);
    }

    
}
