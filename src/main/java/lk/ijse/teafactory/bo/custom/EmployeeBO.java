package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.dto.Empolyeedto;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeBO extends SuperBO {
    boolean save(Empolyeedto empolyeedto) throws SQLException;

    boolean delete(String ID) throws Exception;
    boolean update(Empolyeedto empolyeedto) throws SQLException;

     List<Empolyeedto> getAllEmployees() throws Exception;

    String getNextId() throws SQLException;
}
