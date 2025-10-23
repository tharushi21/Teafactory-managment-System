package lk.ijse.teafactory.entity;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Salary {
    private String salaryId;
    private String employeeId;
    private double basicSalary;
    private double bonuses;
    private double deductions;
    private double netPay;
    private LocalDate paymentDate;
}
