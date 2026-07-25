package main.java.com.airtribe.meditrack;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

import main.java.com.airtribe.meditrack.Enums.AppointmentStatus;
import main.java.com.airtribe.meditrack.Enums.BloodGroup;
import main.java.com.airtribe.meditrack.Enums.DoctorSpecialisation;
import main.java.com.airtribe.meditrack.datastore.AppointmentStore;
import main.java.com.airtribe.meditrack.datastore.DoctorStore;
import main.java.com.airtribe.meditrack.datastore.PatientStore;
import main.java.com.airtribe.meditrack.datastore.BillingStore;
import main.java.com.airtribe.meditrack.entity.Appointment;
import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.entity.Patient;
import main.java.com.airtribe.meditrack.service.AppointmentService;
import main.java.com.airtribe.meditrack.service.DoctorService;
import main.java.com.airtribe.meditrack.service.PatientService;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static DoctorService doctorService;
    private static PatientService patientService;
    private static AppointmentService appointmentService;

    public static void main(String[] args) {

        DoctorStore doctorStore = new DoctorStore();
        PatientStore patientStore = new PatientStore();
        AppointmentStore appointmentStore = new AppointmentStore();
        BillingStore billStore = new BillingStore();

        doctorService = new DoctorService(doctorStore);
        patientService = new PatientService(patientStore);
        appointmentService = new AppointmentService(appointmentStore);

        mainMenu();
    }

    private static void mainMenu() {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("      HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Doctor Management");
            System.out.println("2. Patient Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("0. Exit");

            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    doctorMenu();
                    break;

                case 2:
                    patientMenu();
                    break;

                case 3:
                    appointmentMenu();
                    break;

                case 0:
                    System.out.println("Thank you for using Hospital Management System.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    private static void doctorMenu() {

        while (true) {

            System.out.println("\n========== DOCTOR MANAGEMENT ==========");

            System.out.println("1. Register Doctor");
            System.out.println("2. Search Doctor By ID");
            System.out.println("3. Search Doctor By Name");
            System.out.println("4. Search By Specialization");
            System.out.println("5. View All Doctors");
            System.out.println("0. Back");

            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    registerDoctor();
                    break;

                case 2:

                    System.out.print("Enter Doctor ID : ");

                    Doctor doctor =
                            doctorService.getDoctorById(scanner.nextLine());

                    System.out.println(doctor);

                    break;

                case 3:

                    System.out.print("Enter Name : ");

                    doctorService
                            .searchByName(scanner.nextLine())
                            .forEach(System.out::println);

                    break;

                case 4:

                    searchDoctorBySpecialization();

                    break;

                case 5:

                    doctorService
                            .getAllDoctors()
                            .forEach(System.out::println);

                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void registerDoctor() {

    System.out.println("\n------ Register Doctor ------");

    System.out.print("First Name : ");
    String firstName = scanner.nextLine();

    System.out.print("Last Name : ");
    String lastName = scanner.nextLine();

    System.out.print("Email : ");
    String email = scanner.nextLine();

    System.out.println("Available Specializations");

    for (DoctorSpecialisation s : DoctorSpecialisation.values()) {
        System.out.println(s);
    }

    System.out.print("Specialization : ");

    DoctorSpecialisation specialization =
            DoctorSpecialisation.valueOf(
                    scanner.nextLine().toUpperCase());

    Doctor doctor =
            new Doctor(firstName, lastName, email, specialization);

    doctorService.registerDoctor(doctor);

    System.out.println("Doctor Registered Successfully.");
}
private static void searchDoctorBySpecialization() {

    System.out.println("Available Specializations");

    for (DoctorSpecialisation s : DoctorSpecialisation.values()) {

        System.out.println(s);

    }

    System.out.print("Enter Specialization : ");

    DoctorSpecialisation specialization =
            DoctorSpecialisation.valueOf(
                    scanner.nextLine().toUpperCase());

    doctorService

            .searchBySpecialization(specialization)

            .forEach(System.out::println);
}

private static void patientMenu() {

    while (true) {

        System.out.println("\n========== PATIENT MANAGEMENT ==========");

        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient By ID");
        System.out.println("3. Search Patient By First Name");
        System.out.println("4. Search By Blood Group");
        System.out.println("5. View All Patients");
        System.out.println("0. Back");

        System.out.print("Enter Choice : ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case 1:

                registerPatient();

                break;

            case 2:

                System.out.print("Enter Patient ID : ");

                System.out.println(
                        patientService.getPatientById(
                                scanner.nextLine()));

                break;

            case 3:

                System.out.print("Enter First Name : ");

                patientService

                        .searchByName(scanner.nextLine())

                        .forEach(System.out::println);

                break;

            case 4:

                searchPatientByBloodGroup();

                break;

            case 5:

                patientService

                        .getAllPatients()

                        .forEach(System.out::println);

                break;

            case 0:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
private static void registerPatient() {

    System.out.println("\n------ Register Patient ------");

    System.out.print("First Name : ");
    String firstName = scanner.nextLine();

    System.out.print("Last Name : ");
    String lastName = scanner.nextLine();

    System.out.print("Height (cm) : ");
    double height = Double.parseDouble(scanner.nextLine());

    System.out.print("Weight (kg) : ");
    double weight = Double.parseDouble(scanner.nextLine());

    System.out.print("Email : ");
    String email = scanner.nextLine();

    System.out.println("Available Blood Groups");

    for (BloodGroup b : BloodGroup.values()) {
        System.out.println(b);
    }

    System.out.print("Blood Group : ");

    BloodGroup bloodGroup =
            BloodGroup.valueOf(
                    scanner.nextLine().toUpperCase());

    Patient patient =
            new Patient(firstName, lastName, email, height, weight, bloodGroup);

    patientService.registerPatient(patient);

    System.out.println("Patient Registered Successfully.");
}
private static void searchPatientByBloodGroup() {

    System.out.println("Available Blood Groups");

    for (BloodGroup group : BloodGroup.values()) {

        System.out.println(group);

    }

    System.out.print("Enter Blood Group : ");

    BloodGroup bloodGroup =
            BloodGroup.valueOf(
                    scanner.nextLine().toUpperCase());

    patientService

            .searchByBloodGroup(bloodGroup)

            .forEach(System.out::println);

}
private static void appointmentMenu() {

    while (true) {

        System.out.println("\n========== APPOINTMENT MANAGEMENT ==========");

        System.out.println("1. Book Appointment");
        System.out.println("2. Cancel Appointment");
        System.out.println("3. Search Appointment By ID");
        System.out.println("4. View All Appointments");
        System.out.println("5. View Appointments By Doctor");
        System.out.println("6. View Appointments By Patient");
        System.out.println("7. View Appointments By Status");
        System.out.println("0. Back");

        System.out.print("Enter Choice : ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case 1:
                bookAppointment();
                break;

            case 2:

                System.out.print("Enter Appointment ID : ");

                appointmentService.cancelAppointment(
                        scanner.nextLine());

                System.out.println("Appointment Cancelled.");

                break;

            case 3:

                System.out.print("Enter Appointment ID : ");

                System.out.println(

                        appointmentService.getAppointmentById(
                                scanner.nextLine())

                );

                break;

            case 4:

                appointmentService

                        .getAllAppointments()

                        .forEach(System.out::println);

                break;

            case 5:

                searchAppointmentsByDoctor();

                break;

            case 6:

                searchAppointmentsByPatient();

                break;

            case 7:

                searchAppointmentsByStatus();

                break;

            case 0:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
private static void bookAppointment() {

    System.out.println("\n------ Book Appointment ------");

    System.out.print("Doctor ID : ");

    Doctor doctor =
            doctorService.getDoctorById(scanner.nextLine());

    if (doctor == null) {

        System.out.println("Doctor Not Found.");

        return;
    }

    System.out.print("Patient ID : ");

    Patient patient =
            patientService.getPatientById(scanner.nextLine());

    if (patient == null) {

        System.out.println("Patient Not Found.");

        return;
    }

    System.out.print("Appointment Start Date (yyyy-MM-dd) : ");

    LocalDate startDate =
            LocalDate.parse(scanner.nextLine());

    System.out.print("Appointment Start Time (HH:mm) : ");

    LocalTime startTime =
            LocalTime.parse(scanner.nextLine());

    LocalDateTime appointmentStartDateTime =
            LocalDateTime.of(startDate, startTime);

    System.out.print("Appointment End Date (yyyy-MM-dd) : ");

    LocalDate date =
            LocalDate.parse(scanner.nextLine());

    System.out.print("Appointment End Time (HH:mm) : ");

    LocalTime time =
            LocalTime.parse(scanner.nextLine());

    LocalDateTime appointmentEndDateTime =
            LocalDateTime.of(date, time);

    Appointment appointment =
            new Appointment(doctor, patient, appointmentStartDateTime, appointmentEndDateTime);

    appointmentService.bookAppointment(appointment);

    System.out.println("Appointment Booked Successfully.");
}
private static void searchAppointmentsByDoctor() {

    System.out.print("Doctor ID : ");

    Doctor doctor =
            doctorService.getDoctorById(scanner.nextLine());

    if (doctor == null) {

        System.out.println("Doctor Not Found.");

        return;
    }

    appointmentService

            .searchByDoctor(doctor)

            .forEach(System.out::println);

}
private static void searchAppointmentsByPatient() {

    System.out.print("Patient ID : ");

    Patient patient =
            patientService.getPatientById(scanner.nextLine());

    if (patient == null) {

        System.out.println("Patient Not Found.");

        return;
    }

    appointmentService

            .searchByPatient(patient)

            .forEach(System.out::println);

}
private static void searchAppointmentsByStatus() {

    System.out.println("Available Status");

    for (AppointmentStatus status :
            AppointmentStatus.values()) {

        System.out.println(status);

    }

    System.out.print("Status : ");

    AppointmentStatus status =
            AppointmentStatus.valueOf(

                    scanner.nextLine().toUpperCase()

            );

    appointmentService

            .searchByStatus(status)

            .forEach(System.out::println);

}
private void searchAppointmentsByDate() {

    System.out.print("Date (yyyy-MM-dd) : ");

    LocalDate date =
            LocalDate.parse(scanner.nextLine());

    appointmentService

            .searchByDate(date)

            .forEach(System.out::println);

    }
}
