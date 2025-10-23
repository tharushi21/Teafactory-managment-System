package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Customerdto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerModel {

    public static String findNameById(String selectedId) throws SQLException {
        ResultSet rst = Crudutil.executeQuery(
                "SELECT first_name FROM Customer WHERE customer_id = ?",
                selectedId
        );
        if (rst.next()) {
            return rst.getString("first_name");
        }
        return "";
    }

    public static ArrayList<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {
        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer");
        ArrayList<String> idList = new ArrayList<>();

        while (rst.next()) {
            idList.add(rst.getString("customer_id"));
        }

        return idList;
    }

    public String getNextId() throws SQLException, ClassNotFoundException {

        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer ORDER BY customer_id DESC LIMIT 1");
        char tableChar = 'C';

        if (rst.next()) {
            String lastId = rst.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString = String.format(tableChar + "%03d", nextIdNumber);
            return nextIdString;

        }
        return "C001";
    }

    public ArrayList<Customerdto> getAllCustomers() throws SQLException {
        //    ResultSet rst = Crudutil.executeQuery("SELECT Customer_ID, First_Name, last_Name, contact,Date, Address,  FROM Customer");
        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Customer");

        ArrayList<Customerdto> list = new ArrayList<>();
        while (resultSet.next()) {
            Customerdto customerDto = new Customerdto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6)
            );
            list.add(customerDto);
        }
        return list;
    }

    public boolean saveCustomer(Customerdto customerdto) throws SQLException {
        return Crudutil.executeUpdate(
                "INSERT INTO Customer VALUES (?,?,?,?,?,?)",
                customerdto.getCustomerId(),
                customerdto.getFirstName(),
                customerdto.getLastName(),
                customerdto.getContact(),
                customerdto.getAddress(),
                java.sql.Date.valueOf(String.valueOf(customerdto.getDate()))

        );
    }





    public boolean updateCustomer(Customerdto customerdto) throws SQLException {
        return Crudutil.executeUpdate(
                "update Customer set First_name=?,Last_name=?,  Contact=?,  Address=?, Date=? where Customer_ID=?",
                customerdto.getFirstName(),
                customerdto.getLastName(),
                customerdto.getContact(),
                customerdto.getAddress(),
                customerdto.getDate(),
                customerdto.getCustomerId()


        );
    }

    public boolean deleteCustomer(String customerID) throws SQLException {
        return Crudutil.executeUpdate("delete from Customer where Customer_ID = ?",customerID);
    }

//    public static String findNameById(String selectedId) throws SQLException {
//        ResultSet rst = Crudutil.executeQuery(
//                "SELECT name FROM Customer WHERE customer_id = ?",
//                selectedId
//        );
//        if (rst.next()) {
//            return rst.getString("name");
//        }
//        return "";
//    }
//
//    public static ArrayList<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {
//        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer");
//        ArrayList<String> idList = new ArrayList<>();
//
//        while (rst.next()) {
//            idList.add(rst.getString("customer_id"));
//        }
//
//        return idList;
//    }
//
//    public String getNextId() throws SQLException, ClassNotFoundException {
//
//        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer ORDER BY customer_id DESC LIMIT 1");
//        char tableChar = 'C';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            int nextIdNumber = lastIdNumber + 1;
//            String nextIdString = String.format(tableChar + "%03d", nextIdNumber);
//            return nextIdString;
//
//        }
//        return "C001";
//    }
//
//    public ArrayList<Customerdto> getAllCustomers() throws SQLException {
//        //    ResultSet rst = Crudutil.executeQuery("SELECT Customer_ID, First_Name, last_Name, contact,Date, Address,  FROM Customer");
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Customer");
//
//        ArrayList<Customerdto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            Customerdto customerDto = new Customerdto(
//                    resultSet.getString(1),
//                    resultSet.getString(2),
//                    resultSet.getString(3),
//                    resultSet.getString(4),
//                    resultSet.getString(5),
//                    resultSet.getDate(6)
//            );
//            list.add(customerDto);
//        }
//        return list;
//    }
//
//    public boolean saveCustomer(Customerdto customerdto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Customer VALUES (?,?,?,?,?,?)",
//                customerdto.getCustomerId(),
//                customerdto.getFirstName(),
//                customerdto.getLastName(),
//                customerdto.getContact(),
//                customerdto.getAddress(),
//                java.sql.Date.valueOf(String.valueOf(customerdto.getDate()))
//
//        );
//    }
//
//
//
//
//
//    public boolean updateCustomer(Customerdto customerdto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "update Customer set First_name=?,Last_name=?,  Contact=?,  Address=?, Date=? where Customer_ID=?",
//                customerdto.getFirstName(),
//                customerdto.getLastName(),
//                customerdto.getContact(),
//                customerdto.getAddress(),
//                customerdto.getDate(),
//                customerdto.getCustomerId()
//
//
//        );
//    }
//
//    public boolean deleteCustomer(String customerID) throws SQLException {
//        return Crudutil.executeUpdate("delete from Customer where Customer_ID = ?",customerID);
//    }
//


//    public static String findNameById(String selectedId) throws SQLException {
//        ResultSet rst = Crudutil.executeQuery(
//                "SELECT customer_name FROM Customer WHERE customer_id = ?",
//                selectedId
//        );
//        if (rst.next()) {
//            return rst.getString("customer_name");
//        }
//        return "";
//    }
//
//    public static ArrayList<String> getAllCustomerIds() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT customer_id FROM Customer");
//
//        ArrayList<String> customerIds = new ArrayList<>();
//        while (resultSet.next()) {
//            customerIds.add(resultSet.getString("customer_id"));
//        }
//
//        return customerIds;
//    }
//
//    public String getNextId() throws SQLException, ClassNotFoundException {
//
//        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer ORDER BY customer_id DESC LIMIT 1");
//        char tableChar = 'C';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            int nextIdNumber = lastIdNumber + 1;
//            String nextIdString = String.format(tableChar + "%03d", nextIdNumber);
//            return nextIdString;
//
//        }
//        return "C001";
//    }
//
//    public ArrayList<Customerdto> getAllCustomers() throws SQLException {
//    //    ResultSet rst = Crudutil.executeQuery("SELECT Customer_ID, First_Name, last_Name, contact,Date, Address,  FROM Customer");
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Customer");
//
//        ArrayList<Customerdto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            Customerdto customerDto = new Customerdto(
//                    resultSet.getString(1),
//                    resultSet.getString(2),
//                    resultSet.getString(3),
//                    resultSet.getString(4),
//                    resultSet.getString(5),
//                    resultSet.getDate(6)
//            );
//            list.add(customerDto);
//        }
//        return list;
//    }
//
//    public boolean saveCustomer(Customerdto customerdto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Customer VALUES (?,?,?,?,?,?)",
//                customerdto.getCustomerId(),
//                customerdto.getFirstName(),
//                customerdto.getLastName(),
//                customerdto.getContact(),
//                customerdto.getAddress(),
//                java.sql.Date.valueOf(String.valueOf(customerdto.getDate()))
//
//        );
//    }
//
//
//
//
//
//    public boolean updateCustomer(Customerdto customerdto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "update Customer set First_name=?,Last_name=?,  Contact=?,  Address=?, Date=? where Customer_ID=?",
//                customerdto.getFirstName(),
//                customerdto.getLastName(),
//                customerdto.getContact(),
//                customerdto.getAddress(),
//                customerdto.getDate(),
//                customerdto.getCustomerId()
//
//
//        );
//    }
//
//    public boolean deleteCustomer(String customerID) throws SQLException {
//        return Crudutil.executeUpdate("delete from Customer where Customer_ID = ?",customerID);
//    }
}
