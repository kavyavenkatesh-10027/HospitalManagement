package repository;

import model.Nurse;
import model.Patient;

import java.util.ArrayList;
import java.util.List;

public class NurseRepository {
    private static List<Nurse> allNurses = new ArrayList<>();




    public static List<Nurse> getAllNurses() {
        return allNurses;
    }

    public static Nurse findById(String nurseId) {
        for (Nurse n : allNurses) {
            if (n.getNurseId().equals(nurseId)) {
                return n;
            }
        }
        return null;
    }

    public static void addNewNurse(Nurse newNurse) {
        NurseRepository.allNurses.add(newNurse);
    }
}
