package main.java.com.airtribe.meditrack.util;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import main.java.com.airtribe.meditrack.exception.InvalidEmailException;

public class Validator {
    private static final Pattern VALID_EMAIL_PATTERN = Pattern
            .compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    private static final Pattern VALID_FIRST_NAME_PATTERN = Pattern.compile("^(?=.{1,40}$)\\p{L}+(?:[ '-]\\p{L}+)*$");
    private static final Pattern VALID_LAST_NAME_PATTERN = Pattern.compile("^(?=.{1,60}$)\\p{L}+(?:[ '-]\\p{L}+)*$");
    public static final double MIN_WEIGHT_IN_KG = 0.5;
    public static final double MAX_WEIGHT_IN_KG = 350.0;
    public static final double MIN_HEIGHT_IN_CM = 30.0;
    public static final double MAX_HEIGHT_IN_CM = 300.0;

    public static boolean isValidEmail(String inputEmail) {
        boolean isValid = true;
        if (inputEmail == null) {
            isValid = false;
        } else {
            Matcher matcher = VALID_EMAIL_PATTERN.matcher(inputEmail);
            isValid = matcher.matches();
        }
        if (!isValid) {
            throw new InvalidEmailException("This is not a valid email: " + inputEmail + ".", inputEmail);
        }
        return isValid;
    }

    public static boolean isValidFirstName(String inputFirstName) {
        boolean isValid = true;
        if (inputFirstName == null || inputFirstName.trim().isEmpty()) {
            isValid = false;
        } else {
            Matcher matcher = VALID_FIRST_NAME_PATTERN.matcher(inputFirstName);
            isValid = matcher.matches();
        }
        if (!isValid) {
            throw new IllegalArgumentException("This is not a valid first name: " + inputFirstName + ".");
        }
        return isValid;
    }

    public static boolean isValidLastName(String inputLastName) {
        boolean isValid = true;
        if (inputLastName == null || inputLastName.trim().isEmpty()) {
            isValid = false;
        } else {
            Matcher matcher = VALID_LAST_NAME_PATTERN.matcher(inputLastName);
            isValid = matcher.matches();
        }
        if (!isValid) {
            throw new IllegalArgumentException("This is not a valid last name: " + inputLastName + ".");
        }
        return isValid;
    }

    public static boolean isValidPatientWeight(Double inputWeight) {
        boolean isValid = true;
        if (inputWeight == null) {
            isValid = false;
        }

        if (inputWeight < MIN_WEIGHT_IN_KG || inputWeight > MAX_WEIGHT_IN_KG) {
            isValid = false;
        }

        if (!isValid) {
            throw new IllegalArgumentException("This is not a valid weight for a patient. Valid range is between 0.5 and 350 Kg.");
        }
        return isValid;
    }

    public static boolean isValidPatientHeight(Double inputHeight) {
        boolean isValid = true;
        if (inputHeight == null) {
            isValid = false;
        }

        if (inputHeight < MIN_HEIGHT_IN_CM || inputHeight > MAX_HEIGHT_IN_CM) {
            isValid = false;
        }

        if (!isValid) {
            throw new IllegalArgumentException("This is not a valid height for a patient. Valid range is between 30 and 300 cms.");
        }
        return isValid;
    }

    public static boolean isValidEnrollmentDate(LocalDate inputDate) {
        boolean isValid = true;
        if (inputDate == null) {
            isValid = false;
        }

        if (inputDate.isAfter(LocalDate.now())) {
            isValid = false;
        }

        if (!isValid) {
            throw new IllegalArgumentException(
                    "Enrollment Date is not valid, It cannot be in future: " + inputDate + ".");
        }

        return isValid;
    }
}
