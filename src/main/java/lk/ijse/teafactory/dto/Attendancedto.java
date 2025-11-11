package lk.ijse.teafactory.dto;

import lombok.*;

import java.sql.Time;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Attendancedto {
    private String attendanceID;
    private String employeeID;
    private Date date;
    private double overtime_pay;
    private Time checkInTime;
    private Time checkOutTime;
    private String status;




}
