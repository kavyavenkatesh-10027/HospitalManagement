//package service;
//
//import model.*;
//import repository.*;
//
//import java.util.List;
//
//public class BillingService {
//
//    public void generateBill(String patientId) {
//
//        // 1. Fetch data
//        Consultation consultation = getConsultation(patientId);
//        List<String> medicines = getMedicines(consultation);
//        BedAssignment admission = getAdmission(patientId);
//
//        // 2. Calculate individual costs
//        double consultationFee = calculateConsultationFee(consultation);
//        double medicineCost = calculateMedicineCost(medicines);
//        double admissionCost = calculateAdmissionCost(admission);
//
//        // 3. Calculate total
//        double total = calculateTotal(consultationFee, medicineCost, admissionCost);
//
//        // 4. Create bill object
//        Billing bill = createBill(patientId, consultationFee, medicineCost, admissionCost, total);
//
//        // 5. Save bill
//        saveBill(bill);
//    }
//
//
//    // ================= FETCH METHODS =================
//
//    private Consultation getConsultation(String patientId) {
//        return null;
//    }
//
//    private List<String> getMedicines(Consultation consultation) {
//        return null;
//    }
//
//    private BedAssignment getAdmission(String patientId) {
//        return null;
//    }
//
//
//    // ================= CALCULATION METHODS =================
//
//    private double calculateConsultationFee(Consultation consultation) {
//        return 0;
//    }
//
//    private double calculateMedicineCost(List<String> medicines) {
//        return 0;
//    }
//
//    private double calculateAdmissionCost(BedAssignment admission) {
//        return 0;
//    }
//
//
//    // ================= TOTAL =================
//
//    public double calculateTotal(double consultationFee, double medicineCost, double admissionCost) {
//        return consultationFee + medicineCost + admissionCost;
//    }
//
//
//    // ================= BILL CREATION =================
//
//    private Billing createBill(String patientId,
//                               double consultationFee,
//                               double medicineCost,
//                               double admissionCost,
//                               double total) {
//        return null;
//    }
//
//
//    // ================= SAVE =================
//
//    private void saveBill(Billing bill) {
//
//    }
//}
