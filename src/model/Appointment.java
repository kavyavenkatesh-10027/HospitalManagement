package model;

import utils.IdGenerator;

public class Appointment {
    private String appointmentId; //todo -- no doctor id?
    private String patientId;
    private String departmentId;
    private Slot appointmentTiming;
    public enum STATUS {  //todo -- why public?
        CONFIRMED,
        PENDING,
        CANCELLED,
        COMPLETED
    }
    private STATUS status;
    private int token = 0; //todo -- why redundant initialization?

    public Appointment(Slot appointmentTiming, String patientId, String departmentId, STATUS status){
        this.appointmentId = IdGenerator.generateAppointmentId();
        this.appointmentTiming = appointmentTiming;
        this.patientId = patientId;
        this.departmentId = departmentId;
        this.status = status;
        this.token = IdGenerator.generateToken();
    }

    public String getAppointmentId() {
        return appointmentId;
    }


    public String getPatientId() {
        return patientId;
    }


    public String getDepartmentId() {
        return departmentId;
    }

    public Slot getAppointmentTiming() {
        return appointmentTiming;
    }

    public void setAppointmentTiming(Slot appointmentTiming) {
        this.appointmentTiming = appointmentTiming;
    }

    public STATUS getStatus() {
        return status;
    }

    public void setStatus(STATUS status) {
        this.status = status;
    }
}
