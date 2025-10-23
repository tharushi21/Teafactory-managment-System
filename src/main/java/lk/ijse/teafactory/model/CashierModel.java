//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Cashierdto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class CashierModel {
//    public boolean deleteCashier(String cashierId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Cashier WHERE cashier_id = ?",
//                cashierId
//        );
//    }
//
//
//
//
//
//    public ArrayList<Cashierdto> getAllCashiers() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Cashier");
//
//        ArrayList<Cashierdto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            Cashierdto cashierdto = new Cashierdto(
//                    resultSet.getString("cashier_id"),
//                    resultSet.getString("name"),
//                    resultSet.getString("phone_number"),
//                    resultSet.getString("shift"),
//                    resultSet.getDouble("cash_handled")
//            );
//            list.add(cashierdto);
//        }
//        return list;
//    }
//
//
//
//
//    public boolean saveCashier(Cashierdto cashierDTO) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Cashier VALUES (?,?,?,?,?)",
//                cashierDTO.getCashierId(),
//                cashierDTO.getName(),
//                cashierDTO.getPhone_number(),
//                cashierDTO.getShift(),
//                cashierDTO.getCash_handled()
//        );
//    }
//
//
//    public boolean updateCashier(Cashierdto cashierDTO) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Cashier SET name = ?, phone_number = ?, shift = ?, cash_handled = ? WHERE cashier_id = ?",
//                cashierDTO.getName(),
//                cashierDTO.getPhone_number(),
//                cashierDTO.getShift(),
//                cashierDTO.getCash_handled(),
//                cashierDTO.getCashierId()
//        );
//    }
//
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT cashier_id FROM Cashier ORDER BY cashier_id DESC LIMIT 1");
//        char tableChar = 'C';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            int nextIdNumber = lastIdNumber + 1;
//            String nextIdString = String.format(tableChar + "%03d", nextIdNumber);
//            return nextIdString;
//        }
//        return "C001";
//    }
//}
