package repository;

import model.Slot;

import java.sql.Time;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class SlotRepository {
    //all slots
    private static HashMap<String, List<Slot>> slotDoctorLink = new HashMap<>();

    static {

        Slot mondayMorning = new Slot(DayOfWeek.MONDAY, Time.valueOf("10:00:00"), Time.valueOf("11:00:00"));
        Slot mondayEvening = new Slot(DayOfWeek.MONDAY, Time.valueOf("05:00:00"), Time.valueOf("06:00:00"));
        Slot thursdayMorning = new Slot(DayOfWeek.THURSDAY, Time.valueOf("12:00:00"), Time.valueOf("01:00:00"));
        Slot thursdayEvening = new Slot(DayOfWeek.THURSDAY, Time.valueOf("07:00:00"), Time.valueOf("08:00:00"));
        //todo -- if one slot is booked by a patient to consult doc1, what it shows for doc2?
        List<Slot> doc1 = new ArrayList<>(Arrays.asList(mondayMorning, thursdayMorning));
        List<Slot> doc2 = new ArrayList<>(Arrays.asList(mondayEvening, thursdayMorning));
        List<Slot> doc3 = new ArrayList<>(Arrays.asList(mondayMorning, thursdayEvening));
        slotDoctorLink.put("dept-1", doc1);
        slotDoctorLink.put("dept-2", doc2);
        slotDoctorLink.put("dept-3", doc3);
    }

    public static HashMap<String, List<Slot>> getAllSlots() {
        return slotDoctorLink;
    }

    public static void setAllSlots(HashMap<String, List<Slot>> allSlots) {
        SlotRepository.slotDoctorLink = allSlots;
    }

    public static List<Slot> getSlotByDocId(String docId){
        return slotDoctorLink.get(DoctorRepository.findById(docId).getDepartmentId()); //TODO -- potential crash
    }

    public boolean updateSlot(String doctorId){

        return true;
    }

//    public static List<Time> selectSlot(Doctor doctor, int choice) {
//
//        Map<DayOfWeek, List<List<Time>>> schedule = doctor.getDoctorSchedule();
//
//        int index = 1;
//
//        for (DayOfWeek day : DayOfWeek.values()) {
//
//            if (!schedule.containsKey(day)) continue;
//
//            for (List<Time> slot : schedule.get(day)) {
//
//                if (index == choice) {
//                    System.out.println("Selected: " + day + " | "
//                            + slot.get(0).toLocalTime() + " - "
//                            + slot.get(1).toLocalTime());
//
//                    return slot;
//                }
//
//                index++;
//            }
//        }
//
//        return null;
//    }
}
