package service;

import model.*;
import repository.*;

import java.util.*;

public class AppointmentService {

    public void execute(User user) {
        String patientId = ((Patient) user).getPatientID();
        //todo -- what should service, controller do?
        int depNo = selectDepartment();
        String selectedDepartment = "dept-" + depNo;

        Slot selectedSlot = selectSlot(selectedDepartment);

        if (selectedSlot != null) {
            saveAppointment(selectedSlot, patientId, selectedDepartment);
        }
    }

    private int selectDepartment() {
        System.out.println("Select which department you want to consult:\n");
        DepartmentRepository.showDepartments();

        Scanner scan = new Scanner(System.in);

        while (true) {
            int depNo;
            try {
                depNo = Integer.parseInt(scan.next());
            } catch (Exception e) {
                System.out.println("Invalid input");
                //todo -- returns -1 as department
                return -1;
            }

            if (depNo > 0 &&
                    depNo <= DepartmentRepository.getAllDepartments().size()) {
                return depNo;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }


    public Slot selectSlot(String selectedDepartment) {

        List<Doctor> doctors =
                DoctorRepository.findByDepartment(selectedDepartment);

        if (doctors.isEmpty()) {
            System.out.println("No doctors available");
            return null;
        }

        Map<Integer, Slot> slotMap = new HashMap<>();
        int index = 1;

        for (Doctor doc : doctors) {

            List<Slot> slots =
                    SlotRepository.getSlotByDocId(doc.getDoctorId());

            if (slots == null || slots.isEmpty()) {
                continue;
            }

            for (Slot slot : slots) {

                if (!slot.isAvailable()) continue;

                System.out.println(index + ". " +
                        slot.getDay() + " | " +
                        slot.getStartTime() + " - " +
                        slot.getEndTime());

                slotMap.put(index, slot);
                index++;
            }
        }

        if (slotMap.isEmpty()) {
            System.out.println("No available slots.");
            return null;
        }

        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("\nSelect slot: ");
            int choice;
            try {
                choice = Integer.parseInt(scan.next());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            if (!slotMap.containsKey(choice)) {
                System.out.println("Invalid choice");
            } else {
                Slot selected = slotMap.get(choice);

                System.out.println("Appointment scheduled on " +
                        selected.getDay() + ", " +
                        selected.getStartTime());

                return selected;
            }
        }
    }

    private void saveAppointment(Slot slot,
                                 String patientId,
                                 String departmentId) {

        if (slot.book()) {
            Appointment appointment = new Appointment(
                    slot, patientId, departmentId,
                    Appointment.STATUS.CONFIRMED
            );

            AppointmentRepository.save(appointment);
        } else {
            System.out.println("Booking failed. Try another slot.");
        }
    }
}