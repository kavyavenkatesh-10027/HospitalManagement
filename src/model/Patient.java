package model;

import utils.IdGenerator;

import java.time.LocalDate;

public class Patient extends User{
    private String patientID;
    private String bloodGroup;
    private String fatherName;
    private String motherName;
    private String guardianName;
    private String guardianNum;
    private boolean isPastPatient; //todo -- is this the right way to check?
    private boolean isInPatient=false;

    //todo -- why sending role and ignoring it?
    public Patient(String name, String gender, LocalDate dob, String phnNo, String emailId, String password, Role role, String bloodGroup, String fatherName, String motherName, String guardianName, String guardianNum, boolean isPastPatient){
        super(name, gender, dob, phnNo, emailId, password);
        this.patientID = IdGenerator.generatePatientId();
        this.bloodGroup = bloodGroup;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.guardianName = guardianName;
        this.guardianNum = guardianNum;
        this.isPastPatient = isPastPatient;
        this.role = Role.PATIENT;
    }


    public String getPatientID() {
        return patientID;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getFatherName() {
        return fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public String getGaurdianName() {
        return guardianName;
    }

    public void setGaurdianName(String gaurdianName) {
        this.guardianName = gaurdianName;
    }

    public boolean isPastPatient() {
        return isPastPatient;
    }

    public void setPastPatient(boolean pastPatient) {
        isPastPatient = pastPatient;
    }

    public boolean isInPatient() {
        return isInPatient;
    }

    public void setInPatient(boolean inPatient) {
        isInPatient = inPatient;
    }


    public boolean isRecurringPatient(){
        return false;
    }

    @Override
    public String
    toString() {
        return "\n\nPatient Profile" +
                "Patient ID :" + patientID + '\n' +
                "Name :" + getName() + '\n' +
                "Gender :" + getGender() + '\n' +
                "Age :" + getAge() + '\n' +
                "Contact No :" + getPhnNo() + '\n' +
                "Blood Group :" + bloodGroup + '\n' +
                "Father's Name :" + fatherName + '\n' +
                "Mother's Name :" + motherName + '\n' +
                "Guardian Name :" + guardianName + '\n' +
                "Guardian Contact no." + guardianNum + '\n' +
                "Past Patient :" + isPastPatient + '\n' +
                "Admitted :" + isInPatient + '\n' +
                "Email-Id :" + getEmailId() + '\n'
                ;
    }
}
