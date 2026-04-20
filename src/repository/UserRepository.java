package repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class UserRepository {
    private static List<User> allUsers = new ArrayList<>();
    public static void loadAllUsers() {

        allUsers.clear(); //todo -- why clearing ?

        allUsers.addAll(PatientRepository.getAllPatients());

        allUsers.addAll(DoctorRepository.getAllDoctors());

        allUsers.addAll(NurseRepository.getAllNurses());

        System.out.println("All users loaded successfully!");
    }

    static {
            User p1 = new Patient(
                        "Karthik",
                        "Male",
                        LocalDate.parse("1999-01-02"),
                        "9876500001",
                        "karthik@gmail.com",
                        "pass123",
                        User.Role.PATIENT,
                        "O+",
                        "Ramesh",
                        "Lakshmi",
                        "Suresh",
                        "9876543309",
                        false
                );

            User p2 = new Patient(
                        "Divya",
                        "Female",
                        LocalDate.parse("1999-01-02"),
                        "9876500002",
                        "divya@gmail.com",
                        "pass123",
                        User.Role.PATIENT,
                        "A+",
                        "Mohan",
                        "Geetha",
                        "Ravi",
                        "9876543309",
                        false);

            User p3 = new Patient(
                        "Arun",
                        "Male",
                        LocalDate.parse("1999-01-02"),
                        "9876500003",
                        "arun@gmail.com",
                        "pass123",
                        User.Role.PATIENT,
                        "B+",
                        "Kumar",
                        "Radha",
                        "Mahesh",
                        "9876543309",
                        true
                );

                User p4 = new Patient(
                        "Sneha",
                        "Female",
                        LocalDate.parse("1999-01-02"),
                        "9876500004",
                        "sneha@gmail.com",
                        "pass123",
                        User.Role.PATIENT,
                        "AB+",
                        "Raj",
                        "Anita",
                        "Vikram",
                        "9876543309",
                        true
                );
    allUsers.add(p1);
    allUsers.add(p2);
    allUsers.add(p3);
    allUsers.add(p4);
    PatientRepository.addNewPatient((Patient) p1);
    PatientRepository.addNewPatient((Patient) p2);
    PatientRepository.addNewPatient((Patient) p3);
    PatientRepository.addNewPatient((Patient) p4); //todo -- why downcasting
            }


    public static List<User> getAllUsers() {
        return allUsers; //todo -- returning this ?
    }

    public static void addNewUser(User newUser) {
        allUsers.add(newUser);
    }
}
