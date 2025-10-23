package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.entity.Attendance;

import java.sql.SQLException;
import java.util.List;

public interface AttendanceDAO extends CrudDAO<Attendance> {
  //  List<Customerdto> getAllCustomer() throws SQLException, ClassNotFoundException;
    List<Attendance> getAllAttendance() throws SQLException, ClassNotFoundException;

}
