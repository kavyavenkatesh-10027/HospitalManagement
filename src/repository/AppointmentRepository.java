package repository;

import model.*;

import java.sql.Time;
import java.time.DayOfWeek;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentRepository {

    private static List<Appointment> appointments = new ArrayList<>();

    static {
        appointments.add(
                new Appointment(
                        new Slot(DayOfWeek.MONDAY,
                                Time.valueOf("10:00:00"),
                                Time.valueOf("11:00:00")),
                        "patient-1",
                        "dept-1",
                        Appointment.STATUS.CONFIRMED
                )
        );
    }

    public static void save(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Appointment saved successfully");
    }

    public static Appointment findById(String id) {
        return appointments.stream()
                .filter(a -> a.getAppointmentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static void update(Appointment updated) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getAppointmentId()
                    .equals(updated.getAppointmentId())) {

                appointments.set(i, updated);
                System.out.println("Appointment updated");
                return;
            }
        }
        System.out.println("Appointment not found");
    }

    public static void delete(String id) {
        boolean removed = appointments.removeIf(a ->
                a.getAppointmentId().equals(id));

        System.out.println(removed ?
                "Appointment deleted" :
                "Appointment not found");
    }

    public static List<Appointment> findByPatientId(String patientId) {
        return appointments.stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .collect(Collectors.toList());
    }

    public static List<Appointment> findByDepartmentId(String departmentId) {
        return appointments.stream()
                .filter(a -> a.getDepartmentId() != null &&
                        a.getDepartmentId().equals(departmentId))
                .collect(Collectors.toList());
    }

    public static List<Appointment> findByDepartmentIdAndDay(String departmentId, DayOfWeek day) {

        return appointments.stream()
                .filter(a ->
                        a.getDepartmentId() != null &&
                                a.getDepartmentId().equals(departmentId) &&
                                (day == null || a.getAppointmentTiming().getDay().equals(day))
                )
                .collect(Collectors.toList());
    }
}