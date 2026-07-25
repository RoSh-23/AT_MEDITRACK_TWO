package main.java.com.airtribe.meditrack.datastore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.airtribe.meditrack.Interface.Searchable;
import main.java.com.airtribe.meditrack.entity.Doctor;

public class DoctorStore extends DataStore<Doctor>
        implements Searchable<Doctor> {

    private final Map<String, Doctor> doctorMap =
            new HashMap<>();

    @Override
    public void add(Doctor doctor) {

        super.add(doctor);

        doctorMap.put(doctor.getId(), doctor);
    }

    @Override
    public void remove(Doctor doctor) {

        super.remove(doctor);

        doctorMap.remove(doctor.getId());
    }

    public Doctor findById(String id) {

        return doctorMap.get(id);
    }

    @Override
    public List<Doctor> getAll() {

        return super.getAll();
    }

}
