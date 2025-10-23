package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.SalaryBO;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.SalaryDAO;
import lk.ijse.teafactory.dto.Cashierdto;
import lk.ijse.teafactory.dto.Salarydto;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.Salary;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SalaryBOImpl implements SalaryBO {
 private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
 private final SalaryDAO salaryDAO = DAOFactory.getInstance().getDAO(DAOTypes.SALARY);
    @Override
    public boolean save(Salarydto salarydto) throws SQLException {
        Salary salary =entityDTOConventer.getSalary(salarydto);
       return salaryDAO.save(salary);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return  salaryDAO.delete(ID);
    }

    @Override
    public boolean update(Salarydto salarydto) throws SQLException {
        Salary salary =entityDTOConventer.getSalary(salarydto);
        return  salaryDAO.update(salary);
    }

    @Override
    public String getNextId() throws SQLException {
      List<String> nextId = salaryDAO.getNextId();
      if (nextId.isEmpty()) {
        return null;
      } else {
        return nextId.get(0);
      }
    }

    @Override
    public List<Salarydto> getAllSalary() throws SQLException, ClassNotFoundException {
        List<Salary> salaries = salaryDAO.getAll();
        return entityDTOConventer.getAllSalaries(salaries);
    }

    @Override
    public ArrayList<Salarydto> getAllSalaries() {
        try {
            List<Salary> salaries= salaryDAO.getAll();
            return (ArrayList<Salarydto>) entityDTOConventer.getAllSalaries(salaries);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>(); // Return an empty list in case of an error
        }
    }
}
