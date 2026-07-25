package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.Enums.DoctorSpecialisation;

public class Doctor extends Person{
    private DoctorSpecialisation specialisation;

    public Doctor(String firstName, String lastName, String email ,DoctorSpecialisation specialisation) {
        super(firstName, lastName, email);
        this.specialisation = specialisation;
    }

    public DoctorSpecialisation getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(DoctorSpecialisation specialisation) {
        this.specialisation = specialisation;
    }
}
