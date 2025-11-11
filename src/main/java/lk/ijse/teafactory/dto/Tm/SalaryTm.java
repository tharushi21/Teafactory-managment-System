package lk.ijse.teafactory.dto.Tm;


import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SalaryTm {
    private String salaryId;
    private String employeeId;
    private double basicSalary;
    private double bonuses;
    private double deductions;
    private double netPay;
    private LocalDate paymentDate;

}
