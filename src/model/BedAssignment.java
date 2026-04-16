package model;

import java.time.LocalDate;
import utils.IdGenerator;

public class BedAssignment {
        private String assignmentId;
        private LocalDate assignedDate;
        private LocalDate dischargeDate;
        private String status;

        private int bedId;
        private int patientId;

        public BedAssignment(String assignmentId, LocalDate assignedDate, LocalDate dischargeDate, String status, int bedId, int patientId) {
            this.assignmentId = IdGenerator.generateBedAssignmentId();
            this.assignedDate = assignedDate;
            this.dischargeDate = dischargeDate;
            this.status = status;
            this.bedId = bedId;
            this.patientId = patientId;
        }


        public String getAssignmentId() {
            return assignmentId;
        }


        public LocalDate getAssignedDate() {
            return assignedDate;
        }


        public LocalDate getDischargeDate() {
            return dischargeDate;
        }

        public void setDischargeDate(LocalDate dischargeDate) {
            this.dischargeDate = dischargeDate;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public int getBedId() {
            return bedId;
        }

        public void setBedId(int bedId) {
            this.bedId = bedId;
        }

        public int getPatientId() {
            return patientId;
        }

        public void setPatientId(int patientId) {
            this.patientId = patientId;
        }

}

