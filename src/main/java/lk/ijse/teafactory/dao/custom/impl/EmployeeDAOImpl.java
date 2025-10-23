package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.EmployeeDAO;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.entity.Employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDAOImpl implements EmployeeDAO {
    @Override
    public List<Employee> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Employee");

        ArrayList<Employee> list = new ArrayList<>();
        while (resultSet.next()) {
            Employee employee = new Employee(
                    resultSet.getString("EmployeeID"),
                    resultSet.getString("name"),
                    resultSet.getString("Role"),
                    resultSet.getString("Email"),
                    resultSet.getString("phone_number"),
                    resultSet.getDouble("Salary")
            );
            list.add(employee);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Employee employee) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Employee (EmployeeID, name, Role, Email, phone_number, Salary) VALUES (?,?,?,?,?,?)",
                employee.getEmployeeID(),
                employee.getName(),
                employee.getRole(),
                employee.getEmail(),
                employee.getPhone_number(),
                employee.getSalary()
        );
    }

    @Override
    public boolean update(Employee employee) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Employee SET name=?, Role=?, Email=?, phone_number=?, Salary=? WHERE EmployeeID=?",

                employee.getName(),
                employee.getRole(),
                employee.getEmail(),
                employee.getPhone_number(),
                employee.getSalary(),
                employee.getEmployeeID()

        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute("DELETE FROM Employee WHERE EmployeeID = ?",id);

    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT EmployeeID FROM Employee ORDER BY EmployeeID DESC LIMIT 1");
        if (resultSet.next()) {
            String lastId = resultSet.getString("EmployeeID");
            String tableChar = "E"; // Assuming the ID starts with 'E'
            int lastIdNumber = Integer.parseInt(lastId.substring(1)); // Extract the numeric part
            String nextIdString = String.format(tableChar + "%03d", lastIdNumber + 1);
            return List.of(nextIdString);
        }
        return List.of("E001"); // Default ID if no records exist
    }

    @Override
    public Optional<Employee> findNameById(String id) throws SQLException {
        return Optional.empty();
    }


    @Override
    public List<Employee> getAllEmployees() throws SQLException {
        ResultSet resultSet =SQLUtil.execute("SELECT * FROM Employee");

        ArrayList<Empolyeedto> list = new ArrayList<>();
        while (resultSet.next()) {
            Empolyeedto employee = new Empolyeedto(
                    resultSet.getString("EmployeeID"),
                    resultSet.getString("name"),
                    resultSet.getString("Role"),
                    resultSet.getString("Email"),
                    resultSet.getString("phone_number"),
                    resultSet.getDouble("Salary")
            );
            list.add(employee);
        }
        return List.of();
    }
}
