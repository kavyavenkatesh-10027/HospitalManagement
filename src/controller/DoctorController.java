package controller;

import model.*;
import repository.AppointmentRepository;
import repository.PatientRepository;
import service.ConsultationService;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class DoctorController {

    private ConsultationService consultationService = new ConsultationService();

    public void start(User user) {
        while (true) {
            int choice = showMenu();

            switch (choice) {
                case 1:
                    viewAppointments(user);
                    break;
                case 2:
                    consultPatient(user);
                    break;
                case 3:
                    return;
            }
        }
    }

    private int showMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n1. View My Appointments\n2. Consult Patient\n3. Logout");
        return sc.nextInt();
    }

    public void viewAppointments(User user) {
        String departmentId = ((Doctor) user).getDoctorId(); //todo -- dont downcast
        //todo -- comparing doctor id and department id will never suceed.
        System.out.println("\nSelect Day:\n0-All\n1-MON\n2-TUE\n3-WED\n4-THU\n5-FRI\n6-SAT\n7-SUN");

        Scanner sc = new Scanner(System.in);
        int choice=10;
        try {
            choice = Integer.parseInt(sc.next());
        } catch (Exception e) {
            System.out.println("Invalid input");
        }

        DayOfWeek day = null;

        switch (choice) {
            case 0: break;
            case 1: day = DayOfWeek.MONDAY; break;
            case 2: day = DayOfWeek.TUESDAY; break;
            case 3: day = DayOfWeek.WEDNESDAY; break;
            case 4: day = DayOfWeek.THURSDAY; break;
            case 5: day = DayOfWeek.FRIDAY; break;
            case 6: day = DayOfWeek.SATURDAY; break;
            case 7: day = DayOfWeek.SUNDAY; break;
        }

        List<Appointment> list;
        if(choice==0){
            list =
                    AppointmentRepository.findByDepartmentId(departmentId);
        }else {
            list =
                    AppointmentRepository.findByDepartmentIdAndDay(departmentId, day);
        }
        if (list.isEmpty()) {
            System.out.println("No appointments found");
            return;
        }

        list.forEach(a -> {
            String patientName = PatientRepository
                    .findById(a.getPatientId())
                    .getName(); //todo -- potential crash?

            System.out.println(
                    a.getAppointmentId() + " | " +
                            a.getAppointmentTiming().getStartTime() + "-" +
                            a.getAppointmentTiming().getEndTime() +
                            " | " + patientName
            );
        });
    }

    private void consultPatient(User user) {
        //todo -- doesnt check if the appointment belongs to the doctor
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Appointment ID:");
        String appointmentId = sc.next();

        Appointment appointment = AppointmentRepository.findById(appointmentId);

        if (appointment == null) {
            System.out.println("Invalid Appointment ID");
            return;
        }
        if (appointment.getStatus() == Appointment.STATUS.COMPLETED ){
            System.out.println("Appointment already taken");
            return;
        }

        int numericId = Integer.parseInt(appointmentId.split("-")[1]);

        Consultation consultation =
                consultationService.createConsultation(numericId);
        appointment.setStatus(Appointment.STATUS.PENDING);

        sc.nextLine();

        System.out.println("Enter Diagnosis:");
        String diagnosis = sc.nextLine();
        consultationService.addDiagnosis(consultation, diagnosis);

        System.out.println("Enter Prescription:");
        String prescription = sc.nextLine();
        consultationService.addPrescription(consultation, prescription);

        System.out.println("Is Admission Needed? (true/false):");
        boolean admission = sc.nextBoolean();
        consultationService.decideAdmission(consultation, admission);

        appointment.setStatus(Appointment.STATUS.COMPLETED);
        System.out.println("Consultation Completed Successfully!");
    }
}