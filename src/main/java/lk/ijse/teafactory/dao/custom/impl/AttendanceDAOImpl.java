package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.entity.Attendance;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AttendanceDAOImpl implements AttendanceDAO {

    @Override
    public List<Attendance> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Attendance");
        List<Attendance> list = new ArrayList<>();
        while (resultSet.next()) {
            list.add(new Attendance(
                    resultSet.getString("attendance_id"),
                    resultSet.getString("employee_id"),
                    resultSet.getDate("date"),
                    resultSet.getDouble("overtime_pay"),
                    resultSet.getTime("check_in_time"),
                    resultSet.getTime("check_out_time"),
                    resultSet.getString("status")
            ));
        }
        return list; // ✅ දැන් data ආපහු යනවා
    }



    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Attendance attendance) throws SQLException {
            return SQLUtil.execute(
                "INSERT INTO Attendance (attendance_id, employee_id, date, check_in_time, check_out_time, status, overtime_pay) VALUES (?, ?, ?, ?, ?, ?, ?)",
               attendance.getAttendanceID(),
                attendance.getEmployeeID(),
                attendance.getDate(),
                attendance.getCheckInTime(),
                attendance.getCheckOutTime(),
                attendance.getStatus(),
                attendance.getOvertime_pay()
        );
    }

    @Override
    public boolean update(Attendance attendance) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Attendance SET employee_id=?, date=?, check_in_time=?, check_out_time=?, status=?, overtime_pay=? WHERE attendance_id=?",
                attendance.getEmployeeID(),
                attendance.getDate(),
                attendance.getCheckInTime(),
                attendance.getCheckOutTime(),
                attendance.getStatus(),
                attendance.getOvertime_pay(),
                attendance.getAttendanceID()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM Attendance WHERE attendance_id = ?",
                id
        );

    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT attendance_id FROM Attendance ORDER BY attendance_id DESC LIMIT 1");
        if (rs.next()) {
            String lastId = rs.getString("attendance_id");
            int nextId = Integer.parseInt(lastId.replace("A", "")) + 1;
            return List.of("A" + nextId);
        }
        return List.of("A1");
    }

    @Override
    public Optional<Attendance> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Attendance> getAllAttendance() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.execute("SELECT * FROM Attendance");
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
        return List.of();
    }
}
