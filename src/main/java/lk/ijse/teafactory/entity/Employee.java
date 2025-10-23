package lk.ijse.teafactory.entity;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {
    private String EmployeeID;
    private String name;
    private String Role;
    private String Email;
    private String phone_number;
    private Double Salary;

}
