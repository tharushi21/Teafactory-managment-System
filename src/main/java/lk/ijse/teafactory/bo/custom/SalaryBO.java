package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.OrderDetailsDTO;
import lk.ijse.teafactory.dto.Salarydto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface SalaryBO extends SuperBO {
    boolean save(Salarydto salarydto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Salarydto salarydto) throws SQLException;
    String getNextId() throws SQLException;
List<Salarydto> getAllSalary() throws SQLException, ClassNotFoundException;

    ArrayList<Salarydto> getAllSalaries();
}
