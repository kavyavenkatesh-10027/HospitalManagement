package repository;

import model.*;

import java.sql.Time;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class DoctorRepository {

    private static List<Doctor> allDoctors = new ArrayList<>();

    static {
        allDoctors.addAll(Arrays.asList(
                new Doctor("Dr. Arjun Kumar", "Male", LocalDate.parse("1999-01-02"), "9876543210", "arjun@hospital.com", "pass123", "dept-1", null, true),

                new Doctor("Dr. Meena Ravi", "Female", LocalDate.parse("1996-03-05"), "9123456780", "meena@hospital.com", "pass123", "dept-2", null, true),

                new Doctor("Dr. Priya Nair", "Female", LocalDate.parse("2003-04-19"), "9090909090", "priya@hospital.com", "pass123", "dept-3", null, true)


                ));

    }

    private static List<Time> createSlot(String start, String end) {
        List<Time> slot = new ArrayList<>();
        slot.add(Time.valueOf(start));
        slot.add(Time.valueOf(end));
        return slot;
    }

    public static List<Doctor> getAllDoctors() {
        return allDoctors;
    }

    public static Doctor findById(String doctorId) {
        for (Doctor d : allDoctors) {
            if (d.getDoctorId().equals(doctorId)) {
                return d;
            }
        }
        return null;
    }

    public static List<Doctor> findByDepartment(String departmentId) {
        return allDoctors.stream()
                .filter(d -> d.getDepartmentId().equalsIgnoreCase(departmentId))
                .collect(Collectors.toList());
    }

    public static void printDoctorSchedule(Doctor doctor) {

//        System.out.print("\nSchedule for " + doctor.getName());
//
//        Map<DayOfWeek, List<List<Time>>> schedule = doctor.getDoctorSchedule();
//
//        int index = 1;
//
//        for (DayOfWeek day : DayOfWeek.values()) {
//
//            if (!schedule.containsKey(day)) continue;
//
//            System.out.println("\n" + day + ":");
//
//            List<List<Time>> slots = schedule.get(day);
//
//            for (List<Time> slot : slots) {
//
//                Time start = slot.get(0);
//                Time end = slot.get(1);
//
//                System.out.println(index + ". "
//                        + day + " | "
//                        + start.toLocalTime() + " - "
//                        + end.toLocalTime());
//
//                index++;
//            }
//        }
    }




    public static void addDoctors(Doctor newDoctor) {
        allDoctors.add(newDoctor);
    }

//    public static List<Doctor> findByAvailability() {
//        return allDoctors.stream()
//                .filter(Doctor::isAvailable)
//                .collect(Collectors.toList());
//    }
}