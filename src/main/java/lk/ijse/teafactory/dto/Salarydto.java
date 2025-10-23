package lk.ijse.teafactory.dto;


import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Salarydto {
    private String salaryId;
    private String employeeId;
    private double basicSalary;
    private double bonuses;
    private double deductions;
    private double netPay;
    private LocalDate paymentDate; // <-- Add this field
}

