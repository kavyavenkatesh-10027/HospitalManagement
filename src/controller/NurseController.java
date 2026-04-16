package controller;

import model.*;

public class NurseController {

    public void start(User user) {
        while (true) {
            int choice = showMenu();

            switch (choice) {
                case 1: viewAdmittedPatients(); break;
                case 2: assignBed(); break;
                case 3: dischargePatient(); break;
                case 4: return;
            }
        }
    }

    private int showMenu() { return 0; }

    private void viewAdmittedPatients() {}

    private void assignBed() {}

    private void dischargePatient() {
        triggerBilling();
    }

    private void triggerBilling() {}
}