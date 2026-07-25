package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.util.IdGenerator;
import main.java.com.airtribe.meditrack.util.Validator;
import main.java.com.airtribe.meditrack.Enums.IdType;

public class Person {
    private final String id;
    private String firstName;
    private String lastName;
    private String email;

    // parameterized constructor
    public Person(String firstName, String lastName, String email) {
        Validator.isValidFirstName(firstName);
        Validator.isValidLastName(lastName);
        Validator.isValidEmail(email);

        this.id = IdGenerator.getInstance().getNextId(IdType.PERSON);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // parameterized constructor -- overloading -- without email
    public Person(String firstName, String lastName) {
        Validator.isValidFirstName(firstName);
        Validator.isValidLastName(lastName);

        this.id = IdGenerator.getInstance().getNextId(IdType.PERSON);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        Validator.isValidFirstName(firstName);
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        Validator.isValidLastName(lastName);
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        Validator.isValidEmail(email);
        this.email = email;
    }
}