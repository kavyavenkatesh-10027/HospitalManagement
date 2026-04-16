package model;

import java.time.LocalDate;
import java.util.List;
import utils.IdGenerator;

public class Nurse extends User {
    private String nurseId;
    private List<Ward> assignedWards;
    private String shift;


    Nurse(String name, String gender, LocalDate dob, String phnNo, String emailId, String password, int userId, List<Ward> assignedWards, int nurseId, String shift) {
        super(name, gender, dob, phnNo, emailId, password);
        this.nurseId = IdGenerator.generateNurseId();
        this.assignedWards = assignedWards;
        this.shift = shift;
        this.role = Role.NURSE;
    }


    public String getNurseId() {
        return nurseId;
    }

    public List<Ward> getAssignedWards() {
        return assignedWards;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }
}
