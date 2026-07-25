package main.java.com.airtribe.meditrack.entity;

import java.time.ZonedDateTime;

import main.java.com.airtribe.meditrack.Enums.BloodGroup;
import main.java.com.airtribe.meditrack.util.Validator;

public class Patient extends Person{
    private BloodGroup bloodGroup;
    private Double heightInCms;
    private Double weightInKgs;
    private ZonedDateTime dateOfBirth;
    private Double age;

    public Patient(String firstName, String lastName, String email, Double height, Double weight, BloodGroup bg) {
        super(firstName, lastName, email);
        setHeightInCms(height);
        setWeightInKgs(weight);
        setBloodGroup(bg);
    }

    public BloodGroup getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(BloodGroup bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public Double getHeightInCms() {
        return heightInCms;
    }

    public void setHeightInCms(Double heightInCms) {
        Validator.isValidPatientHeight(heightInCms);
        this.heightInCms = heightInCms;
    }

    public Double getWeightInKgs() {
        return weightInKgs;
    }

    public void setWeightInKgs(Double weightInKgs) {
        Validator.isValidPatientWeight(weightInKgs);
        this.weightInKgs = weightInKgs;
    }

    public ZonedDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(ZonedDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

        public Double getAge() {
        return age;
    }

    public void setAge(Double age) {
        this.age = age;
    }
}
