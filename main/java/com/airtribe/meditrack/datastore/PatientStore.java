package main.java.com.airtribe.meditrack.datastore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.airtribe.meditrack.Interface.Searchable;
import main.java.com.airtribe.meditrack.entity.Patient;


public class PatientStore extends DataStore<Patient>
        implements Searchable<Patient> {

    private final Map<String, Patient> patientMap =
            new HashMap<>();

    @Override
    public void add(Patient patient) {

        super.add(patient);

        patientMap.put(patient.getId(), patient);
    }

    @Override
    public void remove(Patient patient) {

        super.remove(patient);

        patientMap.remove(patient.getId());
    }

    public Patient findById(String id) {

        return patientMap.get(id);
    }

    @Override
    public List<Patient> getAll() {

        return super.getAll();
    }

}
