package model;

import utils.IdGenerator;

import java.time.LocalDate;

class Receptionist extends User { //TODO -- no access modifiers?
    private String receptionistId;
    private String shift;

    Receptionist(String name, String gender, LocalDate dob, String phnNo, String emailId, String password, String receptionistId, String shift) {
        super(name, gender, dob, phnNo, emailId, password);
        this.receptionistId = IdGenerator.generateReceptionistId();
        this.shift = shift;
        this.role = Role.RECEPTIONIST;
    }

    public String getReceptionistId() {
        return receptionistId;
    }

    public String getShift() {
        return shift;
    }

    @Override
    public String toString() {
        return receptionistId + " | " + getName() + " | " +shift;
    }
}
