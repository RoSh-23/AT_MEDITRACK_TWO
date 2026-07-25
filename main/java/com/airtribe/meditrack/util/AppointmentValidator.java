package main.java.com.airtribe.meditrack.util;

import java.util.*;
import java.time.LocalDateTime;

import main.java.com.airtribe.meditrack.entity.Appointment;

public class AppointmentValidator {

    private static AppointmentValidator instance;
    private TreeMap<LocalDateTime, Appointment> appointmentStartDateToAppointmentMap;

    private AppointmentValidator() {
        this.appointmentStartDateToAppointmentMap = new TreeMap<>();
    }

    public static AppointmentValidator getInstance() { // lazy creation
        if(instance == null) {
            instance = new AppointmentValidator();
        }
        return instance;
    }

    public void addEntryToMap(LocalDateTime startDate, Appointment appointment) {
        this.appointmentStartDateToAppointmentMap.put(startDate, appointment);
    }

    private boolean isValidStartDate(LocalDateTime startDateTime) {
        boolean isValid = false;

        LocalDateTime closestStartDateTime = appointmentStartDateToAppointmentMap.floorKey(startDateTime);
        LocalDateTime closestSmallerEndDateTime = appointmentStartDateToAppointmentMap.get(closestStartDateTime).getAppointmentEndDateTime();

        if(closestSmallerEndDateTime.isBefore(startDateTime)) {
            isValid = true;
        }

        return isValid;
    }

    private boolean isValidEndDate(LocalDateTime endDateTime) {
        boolean isValid = false;

        LocalDateTime closestSmallerStartDateTime = appointmentStartDateToAppointmentMap.floorKey(endDateTime);

        if(endDateTime.isBefore(closestSmallerStartDateTime)) {
            isValid = true;
        }

        return isValid;
    }

    public boolean isAppointmentValid(Appointment inputAppointment) {
        boolean isValid = false;
        boolean isStartDateTimeValid = isValidStartDate(inputAppointment.getAppointmentStartDateTime());
        boolean isEndDateTimeValid = isValidEndDate(inputAppointment.getAppointmentEndDateTime());
        if( isStartDateTimeValid && isEndDateTimeValid) {
            isValid = true;
        }

        addEntryToMap(inputAppointment.getAppointmentStartDateTime(), inputAppointment);

        return isValid;
    }
}
