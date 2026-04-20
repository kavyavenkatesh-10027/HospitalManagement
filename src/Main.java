import java.time.LocalDate;
import java.util.Scanner;

import controller.*;
import utils.Validator;
import model.*;
import repository.*;

public class Main {
    public static User currentUser;
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Welcome to Sugah Hospital");
        Main mainCaller = new Main();

        UserRepository.loadAllUsers();
        //todo --- input validation?
        while (true) {
            System.out.println("\nChoose what you want to do");
            System.out.println("1.Login\n2.Sign Up\n3.Exit");

            String option = scan.next();

            switch (option) {
                case "1":
                    //todo -- only patient can login, signup?
                    User user = mainCaller.login();
                    if (user != null) {
                        currentUser = user;
                        System.out.println("You are now inside the application\n");
                        mainCaller.routeUser(user);
                    }
                    break;

                case "2":
                    User newUser = mainCaller.signUp();
                    if (newUser != null) {
                        currentUser = newUser;
                        System.out.println("You are now inside the application\n");
                        mainCaller.routeUser(newUser);
                    }
                    break;

                case "3":
                    mainCaller.exit();
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public User login() {

        System.out.println("Enter your registered email address:");
        String email = scan.next();

        for (User user : UserRepository.getAllUsers()) {

            if (user.getEmailId().equalsIgnoreCase(email)) {

                for (int attempts = 0; attempts < 3; attempts++) {
                    System.out.println("Enter password:");
                    String pswd = scan.next();

                    if (pswd.equals(user.getPassword())) { //todo -- comparing password security vulnerability
                        System.out.println("\nWelcome to Sugah Hospital!");
                        System.out.println("Your Health Is Our Top Priority\n");
                        return user;
                    } else {
                        System.out.println("Incorrect Password");
                    }
                }

                System.out.println("Too many failed attempts.");
                return null;
            }
        }

        System.out.println("Unregistered email. Would you like to sign up? Y/N");
        String choice = scan.next().trim();

        if (choice.equalsIgnoreCase("Y")) {
            return signUp();
        }

        return null;
    }

    public User signUp() {

        String email;

        while (true) {
            System.out.println("Enter a valid email address:");
            email = scan.next().trim();

            if (!Validator.emailValidator(email)) {
                System.out.println("Invalid email format");
                continue;
            }

            boolean exists = false;
            for (User user : UserRepository.getAllUsers()) {
                if (user.getEmailId().equalsIgnoreCase(email)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("Email already exists");
                continue;
            }

            break;
        }

        String pswd;

        while (true) {
            System.out.println("Create a password:");
            pswd = scan.next().trim();

            if (!Validator.passwordValidator(pswd)) {
                System.out.println("Enter a valid password");
                continue;
            }

            System.out.println("Re-enter password:");
            String confirm = scan.next().trim();

            if (confirm.equals(pswd)) {
                System.out.println("Password created successfully");
                break;
            } else {
                System.out.println("Passwords do not match");
            }
        }

        scan.nextLine(); // clear buffer

        System.out.println("Enter your full name:");
        String name = scan.nextLine().trim();

        System.out.println("Enter your contact no:");
        String phnNo = scan.next();

        //todo -- code duplication
        while (!Validator.phnNoValidator(phnNo)) {
            System.out.println("Enter a valid contact no:");
            phnNo = scan.next();
        }

        System.out.println("Enter gender: F/M/O");
        String gender = scan.next().toUpperCase();

        while (!Validator.genderValidator(gender)) {
            System.out.println("Choose from F/M/O:");
            gender = scan.next().toUpperCase();
        }

        LocalDate dob = null;
        //TODO -- What happens if null is passed in this method.
        while (!Validator.dobValidator(dob)) {  //todo -- naming convention and should we check not here.
            try {
                System.out.println("Enter valid age:");
                dob = LocalDate.parse(scan.next());
            } catch (Exception e) {
                System.out.println("Invalid date format");
            }
        }

        String bloodGroup = "";

        System.out.println(
                "Select Blood Group:\n" +
                        "1. O+\n2. O-\n3. A+\n4. A-\n" +
                        "5. B+\n6. B-\n7. AB+\n8. AB-"
        );


        while (true) {
            //todo -- input validation not done
            int option = scan.nextInt();

            switch (option) {
                case 1: bloodGroup = "O+ve"; break;
                case 2: bloodGroup = "O-ve"; break;
                case 3: bloodGroup = "A+ve"; break;
                case 4: bloodGroup = "A-ve"; break;
                case 5: bloodGroup = "B+ve"; break;
                case 6: bloodGroup = "B-ve"; break;
                case 7: bloodGroup = "AB+ve"; break;
                case 8: bloodGroup = "AB-ve"; break;
                default:
                    System.out.println("Invalid choice. Try again.");
                    continue;
            }
            break;
        }

        scan.nextLine();

        System.out.println("Enter name of father:");
        String father = scan.nextLine().trim();

        System.out.println("Enter name of mother:");
        String mother = scan.nextLine().trim();

        String guardian = "";
        while (!Validator.notNullValidator(guardian)) {
            System.out.println("Enter name of guardian (mandatory):");
            guardian = scan.nextLine().trim();
        }

        System.out.println("Enter guardian contact number:");
        String guardianNumber = scan.next();

        while (!Validator.phnNoValidator(guardianNumber)) {
            System.out.println("Enter a valid contact number:");
            guardianNumber = scan.next();
        }

        User newPatient = new Patient(
                name, gender, dob, phnNo, email, pswd,
                User.Role.PATIENT, bloodGroup,
                father, mother, guardian, guardianNumber, false
        );

        PatientRepository.addNewPatient((Patient) newPatient); //todo -- downcasting necessary
        UserRepository.addNewUser(newPatient);

        System.out.println("\nUser created successfully!");
        System.out.println("Patient details: " + newPatient);

        return newPatient;
    }

    public void routeUser(User user) {
    //todo -- polymorphism ?
        switch (user.getRole()) {

            case PATIENT:
                new PatientController().start(user);
                break;

            case DOCTOR:
                new DoctorController().start(user);
                break;

            case NURSE:
                new NurseController().start(user);
                break;

            case RECEPTIONIST:
                new ReceptionistController().start(user);
                break;
        }
    }

    public void exit() {
        System.out.println("Thank you for using Sugah Hospital App");
        System.exit(0);
    }
}