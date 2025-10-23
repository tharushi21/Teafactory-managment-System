package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.CustomerDAO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerDAOImpl implements CustomerDAO {


//    @Override
//    public List<Customer> getAll() throws SQLException {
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
//        return List.of();
//    }


    @Override
    public List<Customer> getAll() throws SQLException {
        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Customer");

        ArrayList<Customer> list = new ArrayList<>();
        while (resultSet.next()) {
            Customer customer = new Customer(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6)
            );
            list.add(customer);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Customer customer) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Customer VALUES (?,?,?,?,?,?)",
                customer.getCustomerId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getContact(),
                customer.getAddress(),
                java.sql.Date.valueOf(String.valueOf(customer.getDate()))

        );
    }

    @Override
    public boolean update(Customer customer) throws SQLException {
        return SQLUtil.execute(
                "update Customer set First_name=?,Last_name=?,  Contact=?,  Address=?, Date=? where Customer_ID=?",
                customer.getFirstName(),
                customer.getLastName(),
                customer.getContact(),
                customer.getAddress(),
                customer.getDate(),
                customer.getCustomerId()


        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        // return SQLUtil.execute("delete from Customer where Customer_ID = ?",customerID);
        return SQLUtil.execute("delete from Customer where Customer_ID=?", id);

    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rst = Crudutil.executeQuery("SELECT customer_id FROM Customer ORDER BY customer_id DESC LIMIT 1");
        char tableChar = 'C';

        if (rst.next()) {
            String lastId = rst.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString = String.format(tableChar + "%03d", nextIdNumber);


        }
        //return "C001";
        return List.of();
    }

//    @Override
//    public List<String> getAllId() throws SQLException {
//        return List.of();
//    }
//
//    @Override
//    public Optional<Customer> findById(String id) throws SQLException {
//        return Optional.empty();
//    }


    @Override
    public Optional<Customer> findNameById(String id) throws SQLException {
        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Customer WHERE Customer_ID=?", id);
        if (resultSet.next()) {
            Customer customer = new Customer(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getDate(6)
            );
            return Optional.of(customer);
        }
        return Optional.empty();
    }

    @Override
    public List<Customerdto> getAllCustomer() throws SQLException, ClassNotFoundException {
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
        return List.of();
    }


}

