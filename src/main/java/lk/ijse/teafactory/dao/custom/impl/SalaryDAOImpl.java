package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.SalaryDAO;
import lk.ijse.teafactory.dto.Salarydto;
import lk.ijse.teafactory.entity.Salary;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SalaryDAOImpl  implements SalaryDAO {
    @Override
    public ArrayList<Salary> getAll() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT * FROM Salary");
        ArrayList<Salary> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Salary(
                    rs.getString("salary_id"),     // <-- fixed
                    rs.getString("employee_id"),   // <-- fixed
                    rs.getDouble("basic_salary"),  // <-- fixed
                    rs.getDouble("bonuses"),
                    rs.getDouble("deductions"),
                    rs.getDouble("net_pay"),       // <-- fixed
                    rs.getDate("payment_date").toLocalDate() // <-- fixed
            ));
        }
        return list;
    }


    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Salary salary) throws SQLException {
        return SQLUtil.execute("INSERT INTO Salary (salary_id, employee_id, basic_salary, bonuses, deductions, net_pay, payment_date) VALUES (?, ?, ?, ?, ?, ?, ?)",
                salary.getSalaryId(), salary.getEmployeeId(), salary.getBasicSalary(),
                salary.getBonuses(), salary.getDeductions(), salary.getNetPay(), salary.getPaymentDate());
    }


    @Override
    public boolean update(Salary salary) throws SQLException {
        return SQLUtil.execute("UPDATE Salary SET employee_id = ?, basic_salary = ?, bonuses = ?, deductions = ?, net_pay = ?, payment_date = ? WHERE salary_id = ?",
                salary.getEmployeeId(), salary.getBasicSalary(), salary.getBonuses(), salary.getDeductions(),
                salary.getNetPay(), salary.getPaymentDate(), salary.getSalaryId());
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute("DELETE FROM Salary WHERE salary_id = ?", id);
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM Salary ORDER BY salary_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            if (lastId != null && lastId.length() > 1) {
                int lastNumber = Integer.parseInt(lastId.substring(1));
                int nextNumber = lastNumber + 1;
                return List.of("S" + String.format("%03d", nextNumber));
            }
        }
        return List.of("S001");

    }

    @Override
    public Optional<Salary> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Salary> getAllSalaries() throws SQLException {
        ArrayList<Salarydto> list = new ArrayList<>();
        ResultSet rs = Crudutil.executeQuery("SELECT * FROM Salary");
        while (rs.next()) {
            Salarydto dto = new Salarydto(
                    rs.getString("salary_id"),
                    rs.getString("employee_id"),
                    rs.getDouble("basic_salary"),
                    rs.getDouble("bonuses"),
                    rs.getDouble("deductions"),
                    rs.getDouble("net_pay"),
                    rs.getDate("payment_date").toLocalDate()
            );
            list.add(dto);
        }
        return List.of();
    }
}
