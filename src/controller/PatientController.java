package controller;

import model.*;
import repository.AppointmentRepository;
import service.AppointmentService;

import java.util.List;
import java.util.Scanner;

public class PatientController {

    private final Scanner scan = new Scanner(System.in);

    public void start(User user) {
        while (true) {
            int choice = showMenu();

            switch (choice) {
                case 1:
                    bookAppointment(user);
                    break;

                case 2:
                    viewAppointments(user);
                    break;

                case 3:
                    editAppointment(user);
                    break;

                case 4:
                    cancelAppointment(user);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Sorry, " + choice + " does not exist.");
            }
        }
    }

    private int showMenu() {

        System.out.println("How shall we assist you?\n" +
                "1. Book My Appointment\n" +
                "2. View My Appointments\n" +
                "3. Edit My Appointment\n" +
                "4. Cancel Appointment\n" +
                "5. Back To Home");

        int choice;
        try {
            choice = Integer.parseInt(scan.next());
            return choice;
        } catch (Exception e) {
            System.out.println("Invalid input");
            return -1;
        }
    }

    private void bookAppointment(User user) {
        new AppointmentService().execute(user);
    }

    private void viewAppointments(User user) {
        String patientId = ((Patient) user).getPatientID(); //todo -- is downcasting safe?

        List<Appointment> appointments =
                AppointmentRepository.findByPatientId(patientId);

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        System.out.println("\nYour Appointments:\n");

        for (Appointment appointment : appointments) {
            Slot slot = appointment.getAppointmentTiming();

            System.out.println(
                    "Appointment ID: " + appointment.getAppointmentId() +
                            "\nDepartment: " + appointment.getDepartmentId() +
                            "\nSlot: " + slot.getDay() +
                            " | " + slot.getStartTime() +
                            " - " + slot.getEndTime() +
                            "\nStatus: " + appointment.getStatus() +
                            "\n"
            );
        }
    }

    private void editAppointment(User user) {
        String patientId = ((Patient) user).getPatientID();

        List<Appointment> appointments =
                AppointmentRepository.findByPatientId(patientId);

        if (appointments.isEmpty()) {
            System.out.println("No appointments available to edit.");
            return;
        }

        viewAppointments(user);

        System.out.print("Enter appointment ID to edit: ");
        String appointmentId = scan.next();

        Appointment existing =
                AppointmentRepository.findById(appointmentId);

        if (existing == null) {
            System.out.println("Appointment not found.");
            return;
        }

        if (!existing.getPatientId().equals(patientId)) {
            System.out.println("You cannot edit this appointment.");
            return;
        }

        AppointmentService service = new AppointmentService();

        Slot newSlot = service.selectSlot(existing.getDepartmentId());

        if (newSlot == null) {
            System.out.println("No slot selected.");
            return;
        }

        newSlot.book(); // book new slot
        //todo -- old slot is unbooked.
        existing.setAppointmentTiming(newSlot);

        AppointmentRepository.update(existing); //todo -- passing same reference, is equals(), hashcode() needed.

        System.out.println("Appointment updated successfully.");
    }

    private void cancelAppointment(User user) {
        String patientId = ((Patient) user).getPatientID();

        List<Appointment> appointments =
                AppointmentRepository.findByPatientId(patientId);

        if (appointments.isEmpty()) {
            System.out.println("No appointments available to cancel.");
            return;
        }

        viewAppointments(user);

        System.out.print("Enter appointment ID to cancel: ");
        String appointmentId = scan.next();

        Appointment existing =
                AppointmentRepository.findById(appointmentId);

        if (existing == null) {
            System.out.println("Appointment not found.");
            return;
        }

        if (!existing.getPatientId().equals(patientId)) {
            System.out.println("You cannot cancel this appointment.");
            return;
        }

        AppointmentRepository.delete(appointmentId); //todo -- should cancelappointment delete or cancel?
        existing.getAppointmentTiming().unbook();
    }
}