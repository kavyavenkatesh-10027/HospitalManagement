package model;


import java.time.LocalDate;
import utils.IdGenerator;

public class Billing {
    private String billId;
    private int patientId;
    private Integer consultId;
    private Integer bedAssignmentId;
    private double consultationFee;
    private double medicineCost;
    private double admissionCost;
    private float totalAmount;  //todo -- datatype consistency?
    private String paymentStatus;
    private LocalDate billDate;


    public Billing(int billId, float totalAmount, String paymentStatus,
                          LocalDate billDate, int patientId,
                          Integer consultId, Integer bedAssignmentId, double consultationFee, double medicineCost, double admissionCost) {
        this.billId = IdGenerator.generateBillId();
        this.totalAmount = totalAmount;  //todo -- should this be generated
        this.paymentStatus = paymentStatus;
        this.billDate = billDate;
        this.patientId = patientId;
        this.consultId = consultId;
        this.bedAssignmentId = bedAssignmentId;
        this.consultationFee = consultationFee;
        this.medicineCost = medicineCost;
        this.admissionCost = admissionCost;
    }


    public String getBillId() {
        return billId;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public int getPatientId() {
        return patientId;
    }

    public Integer getConsultId() {
        return consultId;
    }

    public Integer getBedAssignmentId() {
        return bedAssignmentId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getMedicineCost() {
        return medicineCost;
    }

    public void setMedicineCost(double medicineCost) {
        this.medicineCost = medicineCost;
    }

    public double getAdmissionCost() {
        return admissionCost;
    }

    public void setAdmissionCost(double admissionCost) {
        this.admissionCost = admissionCost;
    }
}
