package model;

import java.time.LocalDate;
import utils.IdGenerator;

public class Consultation {

    private String consultId;  //todo - whose consultation and who consulted
    private int appointmentId;
    private String diagnosis;
    private String prescription;
    private LocalDate consultDate;
    private boolean admissionNeeded;

    public Consultation(String consultId, int appointmentId, String diagnosis,
                        String prescription, LocalDate consultDate, boolean admissionNeeded) {
        this.consultId = IdGenerator.generateConsultationId();
        this.appointmentId = appointmentId;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.consultDate = consultDate;
        this.admissionNeeded = admissionNeeded;
    }

    public String getConsultId() {
        return consultId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }

    public LocalDate getConsultDate() {
        return consultDate;
    }

    public void setConsultDate(LocalDate consultDate) {
        this.consultDate = consultDate;
    }

    public boolean isAdmissionNeeded() {
        return admissionNeeded;
    }

    public void setAdmissionNeeded(boolean admissionNeeded) {
        this.admissionNeeded = admissionNeeded;
    }
}