package lk.ijse.teafactory.entity;

import lombok.*;

import java.sql.Time;
import java.util.Date;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Attendance {
    private String attendanceID;
    private String employeeID;
    private Date date;
    private double overtime_pay;
    private Time checkInTime;
    private Time checkOutTime;
    private String status;
}
