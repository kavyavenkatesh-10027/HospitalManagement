package model;

import utils.IdGenerator;
public class Bed {
    private final int bedId;
    private final String bedNumber;  //todo -- why bedid and number?
    private String bedType;
    private boolean isOccupied;

    public Bed(int bedId, String bedNumber, String bedType, boolean isOccupied) {
        this.bedId = bedId; //todo -- why set bedid here?
        this.bedNumber = bedNumber;
        this.bedType = bedType;
        this.isOccupied = isOccupied;
    }

    public int getBedId() {
        return bedId;
    }



    public String getBedNumber() {
        return bedNumber;
    }



    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public void addBed(){
    //todo -- should add bed be done in this model ?
    }
}
