package model;

import java.util.List;

public class Ward {
    private String wardId;
    private String wardName;
    private String wardType; //todo -- should ward type be string?
    private int totalBeds; //todo -- why required ? can be derived from beds list size
    private int availableBeds; //todo -- why required ?
    private List<Bed> beds;

    public Ward(String wardId, String wardName, String wardType, int totalBeds, int availableBeds, List<Bed> beds) {
        this.wardId = wardId;
        this.wardName = wardName;
        this.wardType = wardType;
        this.totalBeds = totalBeds;
        this.availableBeds = availableBeds;
        this.beds = beds;
    }

    public String getWardId() {
        return wardId;
    }

    public void setWardId(String wardId) {
        this.wardId = wardId;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public String getWardType() {
        return wardType;
    }

    public void setWardType(String wardType) {
        this.wardType = wardType;
    }

    public int getTotalBeds() {
        return totalBeds;
    }

    public void setTotalBeds(int totalBeds) {
        this.totalBeds = totalBeds;
    }

    public int getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(int availableBeds) {
        this.availableBeds = availableBeds;
    }

    public List<Bed> getBeds() {
        return beds;
    }

    public void setBeds(List<Bed> beds) {
        this.beds = beds;
    }
}
