package repository;

import model.Consultation;

import java.util.ArrayList;
import java.util.List;

public class ConsultationRepository {

    private static List<Consultation> consultations = new ArrayList<>();

    public static void save(Consultation consultation) {
        consultations.add(consultation);
        System.out.println("Consultation saved successfully!");
    }

    public static Consultation findByAppointmentId(int appointmentId) {
        return consultations.stream()
                .filter(c -> c.getAppointmentId() == appointmentId)
                .findFirst()
                .orElse(null);
    }

    public static List<Consultation> findAll() {
        return consultations;
    }
}