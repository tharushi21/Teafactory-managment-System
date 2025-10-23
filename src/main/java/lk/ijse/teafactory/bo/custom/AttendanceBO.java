package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Customerdto;

import java.sql.SQLException;
import java.util.List;

public interface AttendanceBO extends SuperBO {

    boolean save(Attendancedto attendancedto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Attendancedto attendancedto) throws SQLException;
    String getNextId() throws SQLException;
    List<Attendancedto> getAllAttendance() throws SQLException, ClassNotFoundException;

}
