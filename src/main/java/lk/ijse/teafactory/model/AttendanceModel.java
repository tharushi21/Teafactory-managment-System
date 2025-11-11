//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Attendancedto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class AttendanceModel {
//
//    public boolean saveAttendance(Attendancedto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Attendance (employee_id, date, check_in_time, check_out_time, status, overtime_pay) VALUES (?, ?, ?, ?, ?, ?)",
//                dto.getEmployeeID(),
//                dto.getDate(),
//                dto.getCheckInTime(),
//                dto.getCheckOutTime(),
//                dto.getStatus(),
//                dto.getOvertime_pay()
//        );
//    }
//
//    public boolean updateAttendance(Attendancedto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Attendance SET employee_id=?, date=?, check_in_time=?, check_out_time=?, status=?, overtime_pay=? WHERE attendance_id=?",
//                dto.getEmployeeID(),
//                dto.getDate(),
//                dto.getCheckInTime(),
//                dto.getCheckOutTime(),
//                dto.getStatus(),
//                dto.getOvertime_pay(),
//                dto.getAttendanceID()
//        );
//    }
//
//    public boolean deleteAttendance(String attendanceId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Attendance WHERE attendance_id = ?",
//                attendanceId
//        );
//    }
//
//    public ArrayList<Attendancedto> getAllAttendance() throws SQLException {
//        ResultSet rs = Crudutil.executeQuery("SELECT * FROM Attendance");
//        ArrayList<Attendancedto> list = new ArrayList<>();
//
//        while (rs.next()) {
//           Attendancedto dto = new Attendancedto(
//                    rs.getString("attendance_id"),
//                    rs.getString("employee_id"),
//                    rs.getDate("date"),
//                    rs.getDouble("overtime_pay"),
//                    rs.getTime("check_in_time"),
//                    rs.getTime("check_out_time"),
//                    rs.getString("status")
//            );
//            list.add(dto);
//        }
//        return list;
//    }
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT attendance_id FROM Attendance ORDER BY attendance_id DESC LIMIT 1");
//        if (rst.next()) {
//            int lastId = Integer.parseInt(rst.getString(1));
//            return String.valueOf(lastId + 1);
//        }
//        return "1";
//    }
//
//}
package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Attendancedto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AttendanceModel {

    public boolean saveAttendance(Attendancedto dto) throws SQLException {
        return Crudutil.executeUpdate(
                "INSERT INTO Attendance (attendance_id, employee_id, date, check_in_time, check_out_time, status, overtime_pay) VALUES (?, ?, ?, ?, ?, ?, ?)",
                dto.getAttendanceID(),
                dto.getEmployeeID(),
                dto.getDate(),
                dto.getCheckInTime(),
                dto.getCheckOutTime(),
                dto.getStatus(),
                dto.getOvertime_pay()
        );
    }

    public boolean updateAttendance(Attendancedto dto) throws SQLException {
        return Crudutil.executeUpdate(
                "UPDATE Attendance SET employee_id=?, date=?, check_in_time=?, check_out_time=?, status=?, overtime_pay=? WHERE attendance_id=?",
                dto.getEmployeeID(),
                dto.getDate(),
                dto.getCheckInTime(),
                dto.getCheckOutTime(),
                dto.getStatus(),
                dto.getOvertime_pay(),
                dto.getAttendanceID()
        );
    }

    public boolean deleteAttendance(String attendanceId) throws SQLException {
        return Crudutil.executeUpdate(
                "DELETE FROM Attendance WHERE attendance_id = ?",
                attendanceId
        );
    }

    public ArrayList<Attendancedto> getAllAttendance() throws SQLException {
        ResultSet rs = Crudutil.executeQuery("SELECT * FROM Attendance");
        ArrayList<Attendancedto> list = new ArrayList<>();

        while (rs.next()) {
            Attendancedto dto = new Attendancedto(
                    rs.getString("attendance_id"),
                    rs.getString("employee_id"),
                    rs.getDate("date"),
                    rs.getDouble("overtime_pay"),
                    rs.getTime("check_in_time"),
                    rs.getTime("check_out_time"),
                    rs.getString("status")
            );
            list.add(dto);
        }
        return list;
    }

    public String getNextId() throws SQLException {
        ResultSet rst = Crudutil.executeQuery("SELECT attendance_id FROM Attendance ORDER BY CAST(attendance_id AS UNSIGNED) DESC LIMIT 1");
        if (rst.next()) {
            int lastId = Integer.parseInt(rst.getString(1));
            return String.valueOf(lastId + 1);
        }
        return "1";
    }
}
