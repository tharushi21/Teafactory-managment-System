package lk.ijse.teafactory.bo.util;

import lk.ijse.teafactory.dto.Attendancedto;

import lk.ijse.teafactory.entity.Attendance;

import java.util.ArrayList;
import java.util.List;


public class AttendanceEntityDTOConventer {
    public Attendance getAttendance(Attendancedto attendancedto) {
        return new Attendance(
                attendancedto.getAttendanceID(),
                attendancedto.getEmployeeID(),
                attendancedto.getDate(),
                attendancedto.getOvertime_pay(),
                attendancedto.getCheckInTime(),
                attendancedto.getCheckOutTime(),
                attendancedto.getStatus()
        );
    }
    public Attendancedto getAllAttendance(Attendance attendance) {
        return new Attendancedto(

                attendance.getAttendanceID(),
                attendance.getEmployeeID(),
                attendance.getDate(),
                attendance.getOvertime_pay(),
                attendance.getCheckInTime(),
                attendance.getCheckOutTime(),
                attendance.getStatus()
        );
    }
    public List<Attendancedto> getAllAttendance(List<Attendance> attendanceList) {
        List<Attendancedto> dtoList = new ArrayList<>();
        for (Attendance attendance : attendanceList) {
            dtoList.add(getAllAttendance(attendance));
        }
        return dtoList;
    }
}
