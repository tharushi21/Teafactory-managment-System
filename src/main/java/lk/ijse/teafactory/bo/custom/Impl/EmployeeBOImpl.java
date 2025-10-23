package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.EmployeeBO;
import lk.ijse.teafactory.bo.util.EmployeeEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.EmployeeDAO;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.entity.Employee;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeBOImpl implements EmployeeBO {

    private final EmployeeEntityDTOConventer entityDTOConventer = new EmployeeEntityDTOConventer();

private final EmployeeDAO employeeDAO = DAOFactory.getInstance().getDAO(DAOTypes.EMPLOYEE);
    @Override
    public boolean save(Empolyeedto empolyeedto) throws SQLException {
        if (empolyeedto.getEmployeeID() == null || empolyeedto.getEmployeeID().isEmpty()) {
            empolyeedto.setEmployeeID(getNextId());
        }
        Employee employeeEntity = entityDTOConventer.getEmployee(empolyeedto);
        return employeeDAO.save(employeeEntity);
    }

    @Override
    public boolean delete(String ID) throws Exception {
      return  employeeDAO.delete(ID);
    }

    @Override
    public boolean update(Empolyeedto empolyeedto) throws SQLException {
        Employee employeeEntity = entityDTOConventer.getEmployee(empolyeedto);
        return employeeDAO.update(employeeEntity);
    }

    @Override
    public List<Empolyeedto> getAllEmployees() throws Exception {
     List<Employee> employees = employeeDAO.getAll();
     return EmployeeEntityDTOConventer.getAllEmployees(employees);


    }

    @Override
    public String getNextId() throws SQLException {
        List<String> ids = employeeDAO.getNextId();
        if (ids.isEmpty()) {
            return "E001";
        } else {
            String lastId = ids.get(0);
            int idNumber = Integer.parseInt(lastId.replace("E", "")) + 1;
            return "E" + String.format("%03d", idNumber);
        }
    }
}
