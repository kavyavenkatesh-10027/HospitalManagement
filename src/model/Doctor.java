package model;

import utils.IdGenerator;

import java.sql.Time;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import utils.IdGenerator;

public class Doctor extends User{
        private String doctorId;
        private String departmentId;
        private Boolean isAvailable;

        public Doctor(String name, String gender, LocalDate dob, String phnNo, String emailId, String password, String  departmentId, String doctorId, Boolean isAvailable){
            super(name, gender, dob, phnNo, emailId, password);
            this.doctorId = IdGenerator.generateDoctorId();
            this.departmentId = departmentId;
            this.isAvailable = isAvailable;
            this.role = Role.DOCTOR;
        }

    public String getDoctorId() {
            return doctorId;
        }


        public String getDepartmentId() {
            return departmentId;
        }

        public void setDepartmentId(String departmentId) {
            this.departmentId = departmentId;
        }


        public void updateAvailability(DayOfWeek day){

        }

        public boolean isAvailable() {
            return isAvailable;  //todo -- primitive or wrapper
        }
}

