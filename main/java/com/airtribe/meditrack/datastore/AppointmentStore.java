package main.java.com.airtribe.meditrack.datastore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.airtribe.meditrack.Interface.Searchable;
import main.java.com.airtribe.meditrack.entity.Appointment;


public class AppointmentStore extends DataStore<Appointment>
        implements Searchable<Appointment> {

    private final Map<String, Appointment> appointmentMap =
            new HashMap<>();

    @Override
    public void add(Appointment appointment) {

        super.add(appointment);

        appointmentMap.put(
                appointment.getId(),
                appointment);
    }

    @Override
    public void remove(Appointment appointment) {

        super.remove(appointment);

        appointmentMap.remove(
                appointment.getId());
    }

    public Appointment findById(String id) {

        return appointmentMap.get(id);
    }

    @Override
    public List<Appointment> getAll() {

        return super.getAll();
    }

}
