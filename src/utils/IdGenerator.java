package utils;

public class IdGenerator {
    private static long userId=1;
    private static long receptionistId=1;
    private static long patientId=1;
    private static long departmentId=1;
    private static long doctorId=1;
    private static long nurseId=1;
    private static long appointmentId=1;
    private static long consultationId=1;
    private static int token=1;
    private static long billId=1;
    private static long assignmentId=1;


    public static String generateUserId() {
        return "user-"+userId++;
    }

    public static String generateReceptionistId() {
        return "recept-"+receptionistId++;
    }

    public static String generatePatientId() {
        return "patient-"+patientId++;
    }

    public static String generateDepartmentId() {
        return "dept-"+departmentId++;
    }

    public static String generateDoctorId() {
        return "doctor-"+doctorId++;
    }

    public static String generateNurseId() {
        return "nurse-"+nurseId++;
    }

    public static String generateAppointmentId() {
        return "appoint-"+appointmentId++;
    }

    public static String generateConsultationId() {
        return "appoint-"+consultationId++;
    }

    public static int generateToken() {
        return token++;
    }

    public static String generateBillId() {
        return "appoint-"+billId++;
    }

    public static String generateBedAssignmentId() {
        return "appoint-"+billId++;
    }
}
