package service;

import model.Consultation;
import repository.ConsultationRepository;

import java.time.LocalDate;

public class ConsultationService {

    public Consultation createConsultation(int appointmentId) {
        Consultation consultation = new Consultation(
                null,
                appointmentId,
                null,
                null,
                LocalDate.now(),
                false
        );

        ConsultationRepository.save(consultation);
        return consultation;
    }

    public void addDiagnosis(Consultation consultation, String diagnosis) {
        consultation.setDiagnosis(diagnosis);
    }

    public void addPrescription(Consultation consultation, String prescription) {
        consultation.setPrescription(prescription);
    }

    public void decideAdmission(Consultation consultation, boolean admissionNeeded) {
        consultation.setAdmissionNeeded(admissionNeeded);
    }
}