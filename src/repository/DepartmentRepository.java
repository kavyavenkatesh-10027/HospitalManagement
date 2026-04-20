package repository;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class DepartmentRepository {
    private static List<Department> allDepartments = new ArrayList<>();
    static {
        Department dep1 = new Department("Cardiology");
        Department dep2 = new Department("Neurology");
        Department dep3 = new Department("General Physician");

        allDepartments.add(dep1);
        allDepartments.add(dep2);
        allDepartments.add(dep3);
    }

    public static List<Department> getAllDepartments() {
        return allDepartments;
    }

    public void addDepartment(String depName){ //todo -- why everything is static other than this
        Department newDep = new Department(depName);
        allDepartments.add(newDep);
        System.out.println("New department "+newDep.getDepartmentName()+" ("+newDep.getDepId()+") has been created successfully");
    }


    public static void showDepartments(){
        for(int i=0; i<allDepartments.size(); i++){
            System.out.println(i+1+". "+allDepartments.get(i).getDepartmentName());
        }
    }

    public static Department findById(String departmentId) {
        for (Department d : allDepartments) {
            if (d.getDepId().equals(departmentId)) {
                return d;
            }
        }
        return null;
    }
}
