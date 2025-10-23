package lk.ijse.teafactory.bo.util;

import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.entity.Attendance;
import lk.ijse.teafactory.entity.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeEntityDTOConventer {
    public static List<Empolyeedto> getAllEmployees(List<Employee> employeeList) {
        List<Empolyeedto> dtoList = new ArrayList<>();
        EmployeeEntityDTOConventer converter = new EmployeeEntityDTOConventer();
        for (Employee employee : employeeList) {
            dtoList.add(converter.getAllEmpolyees(employee));
        }
        return dtoList;
    }


    public Employee getEmployee(Empolyeedto empolyeedto) {
        return new Employee(
                empolyeedto.getEmployeeID(),
                empolyeedto.getName(),
                empolyeedto.getRole(),
                empolyeedto.getEmail(),
                empolyeedto.getPhone_number(),
                empolyeedto.getSalary()

        );
    }
    public Empolyeedto getAllEmpolyees(Employee employee) {
        return new Empolyeedto(
                employee.getEmployeeID(),
                employee.getName(),
                employee.getRole(),
                employee.getEmail(),
                employee.getPhone_number(),
                employee.getSalary()

        );


    }

}
