//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Empolyeedto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class EmployeeModel {
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT EmployeeID FROM Employee ORDER BY EmployeeID DESC LIMIT 1");
//        char tableChar = 'E';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            String nextIdString = String.format(tableChar + "%03d", lastIdNumber + 1);
//            return nextIdString;
//        }
//        return "E001";
//    }
//
//    public boolean saveEmployee(Empolyeedto empolyeedto) throws SQLException {
//        if (empolyeedto.getEmployeeID() == null || empolyeedto.getEmployeeID().isEmpty()) {
//            empolyeedto.setEmployeeID(getNextId());
//        }
//        return Crudutil.executeUpdate(
//                "INSERT INTO Employee (EmployeeID, name, Role, Email, phone_number, Salary) VALUES (?,?,?,?,?,?)",
//                empolyeedto.getEmployeeID(),
//                empolyeedto.getName(),
//                empolyeedto.getRole(),
//                empolyeedto.getEmail(),
//                empolyeedto.getPhone_number(),
//                empolyeedto.getSalary()
//        );
//    }
//
//    public boolean deleteEmployee(String employeeId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Employee WHERE EmployeeID = ?",
//                employeeId
//        );
//    }
//
//
//    public ArrayList<Empolyeedto> getAllEmployees() throws SQLException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Employee");
//
//        ArrayList<Empolyeedto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            Empolyeedto employee = new Empolyeedto(
//                    resultSet.getString("EmployeeID"),
//                    resultSet.getString("name"),
//                    resultSet.getString("Role"),
//                    resultSet.getString("Email"),
//                    resultSet.getString("phone_number"),
//                    resultSet.getDouble("Salary")
//            );
//            list.add(employee);
//        }
//        return list;
//    }
//
//    public boolean updateEmployee(Empolyeedto employeedto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Employee SET name=?, Role=?, Email=?, phone_number=?, Salary=? WHERE EmployeeID=?",
//
//                employeedto.getName(),
//                employeedto.getRole(),
//                employeedto.getEmail(),
//                employeedto.getPhone_number(),
//                employeedto.getSalary(),
//                employeedto.getEmployeeID()
//
//        );
//    }
//}
