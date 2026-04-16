package controller;

import model.*;

public class ReceptionistController {

    public void start(User user) {
        while (true) {
            int choice = showMenu();

            switch (choice) {
                case 1: registerPatient(); break;
                case 2: viewAppointments(); break;
                case 3: generateBill(); break;
                case 4: return;
            }
        }
    }


    private int showMenu() { return 0; }

    private void registerPatient() {}

    private void viewAppointments() {}

    private void generateBill() {}
}
