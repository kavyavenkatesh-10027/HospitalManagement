package model;

import utils.IdGenerator;

import java.sql.Time;
import java.util.List;
import utils.IdGenerator;

public class Department {
    private String depId;
    private String departmentName;

    public Department(String departmentName){
        this.depId = IdGenerator.generateDepartmentId();
        this.departmentName = departmentName;
    }
    public String getDepId() {
        return depId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
