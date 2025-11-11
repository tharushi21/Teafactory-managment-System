//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Salarydto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class SalaryModel {
//
//    public boolean saveSalary(Salarydto dto) throws SQLException {
//        return Crudutil.executeUpdate("INSERT INTO Salary (salary_id, employee_id, basic_salary, bonuses, deductions, net_pay) VALUES (?, ?, ?, ?, ?, ?)",
//                dto.getSalaryId(), dto.getEmployeeId(), dto.getBasicSalary(),
//                dto.getBonuses(), dto.getDeductions(), dto.getNet_Pay());
//    }
//
//    public boolean updateSalary(Salarydto dto) throws SQLException {
//        return Crudutil.executeUpdate("UPDATE Salary SET employee_id = ?, basic_salary = ?, bonuses = ?, deductions = ?, net_pay = ? WHERE salary_id = ?",
//                dto.getEmployeeId(), dto.getBasicSalary(), dto.getBonuses(), dto.getDeductions(),
//                dto.getNet_Pay(), dto.getSalaryId());
//    }
//
//    public boolean deleteSalary(String salaryId) throws SQLException {
//        return Crudutil.executeUpdate("DELETE FROM Salary WHERE salary_id = ?", salaryId);
//    }
//
//    public ArrayList<Salarydto> getAllSalaries() throws SQLException {
//        ArrayList<Salarydto> list = new ArrayList<>();
//        ResultSet rs = Crudutil.executeQuery("SELECT * FROM Salary");
//        while (rs.next()) {
//            Salarydto dto = new Salarydto(
//                    rs.getString("salary_id"),
//                    rs.getString("employee_id"),
//                    rs.getDouble("basic_salary"),
//                    rs.getDouble("bonuses"),
//                    rs.getDouble("deductions"),
//                    rs.getDouble("net_pay")
//            );
//            list.add(dto);
//        }
//        return list;
//    }
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT salary_id FROM Salary ORDER BY salary_id DESC LIMIT 1");
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            if (lastId != null && lastId.length() > 1) {
//                int lastNumber = Integer.parseInt(lastId.substring(1));
//                int nextNumber = lastNumber + 1;
//                return "S" + String.format("%03d", nextNumber);
//            }
//        }
//        return "S001"; // Table is empty or lastId invalid, so return first id
//    }
//
//}
package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Salarydto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class SalaryModel {

    public boolean saveSalary(Salarydto dto) throws SQLException {
        return Crudutil.executeUpdate("INSERT INTO Salary (salary_id, employee_id, basic_salary, bonuses, deductions, net_pay, payment_date) VALUES (?, ?, ?, ?, ?, ?, ?)",
                dto.getSalaryId(), dto.getEmployeeId(), dto.getBasicSalary(),
                dto.getBonuses(), dto.getDeductions(), dto.getNetPay(), dto.getPaymentDate());
    }

    public boolean updateSalary(Salarydto dto) throws SQLException {
        return Crudutil.executeUpdate("UPDATE Salary SET employee_id = ?, basic_salary = ?, bonuses = ?, deductions = ?, net_pay = ?, payment_date = ? WHERE salary_id = ?",
                dto.getEmployeeId(), dto.getBasicSalary(), dto.getBonuses(), dto.getDeductions(),
                dto.getNetPay(), dto.getPaymentDate(), dto.getSalaryId());
    }

    public boolean deleteSalary(String salaryId) throws SQLException {
        return Crudutil.executeUpdate("DELETE FROM Salary WHERE salary_id = ?", salaryId);
    }

    public ArrayList<Salarydto> getAllSalaries() throws SQLException {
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
        return list;
    }

    public String getNextId() throws SQLException {
        ResultSet rst = Crudutil.executeQuery("SELECT salary_id FROM Salary ORDER BY salary_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            if (lastId != null && lastId.length() > 1) {
                int lastNumber = Integer.parseInt(lastId.substring(1));
                int nextNumber = lastNumber + 1;
                return "S" + String.format("%03d", nextNumber);
            }
        }
        return "S001";
    }
}
