package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.AttendanceBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.entity.Attendance;

import java.sql.SQLException;
import java.util.List;

public class AttendanceBOImpl implements AttendanceBO {
    private final AttendanceEntityDTOConventer attendanceEntityDTOConventer = new AttendanceEntityDTOConventer();
    private final AttendanceDAO attendanceDAO = DAOFactory.getInstance().getDAO(DAOTypes.ATTENDANCE);
    @Override
    public boolean save(Attendancedto attendancedto) throws SQLException {
        Attendance attendance = attendanceEntityDTOConventer.getAttendance(attendancedto);
        return attendanceDAO.save(attendance);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return attendanceDAO.delete(ID);
    }

    @Override
    public boolean update(Attendancedto attendancedto) throws SQLException {
        Attendance attendance = attendanceEntityDTOConventer.getAttendance(attendancedto);
        return attendanceDAO.update(attendance);
    }

    @Override
    public String getNextId() throws SQLException {
        List<String> nextId = attendanceDAO.getNextId();
        if (nextId.isEmpty()) {
            return "A001";
        } else {
            String lastId = nextId.get(0);
            int idNumber = Integer.parseInt(lastId.replace("A", "")) + 1;
            return "A" + String.format("%03d", idNumber);
        }
    }

    @Override
    public List<Attendancedto> getAllAttendance() throws SQLException, ClassNotFoundException {
        List<Attendance> attendances = attendanceDAO.getAll();
        return attendanceEntityDTOConventer.getAllAttendance(attendances);
    }
}
