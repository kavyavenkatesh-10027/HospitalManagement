package repository;

import java.util.ArrayList;
import java.util.List;
import model.*;

public class PatientRepository {
    private static List<Patient> allPatients = new ArrayList<>();

    public static List<Patient> getAllPatients() {
        return allPatients;
    }

    public static Patient findById(String patientId) {
        for (Patient p : allPatients) {
            if (p.getPatientID().equals(patientId)) {
                return p;
            }
        }
        return null;
    }
    
    public static void addNewPatient(Patient newPatient) {
        PatientRepository.allPatients.add(newPatient);
    } //todo -- why no delete ?
}