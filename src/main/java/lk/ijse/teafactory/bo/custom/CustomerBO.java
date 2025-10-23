package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.entity.Customer;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CustomerBO extends SuperBO {
   // List<Customerdto> getAllCustomers() throws Exception;
   List<Customerdto> getAllCustomers() throws SQLException, ClassNotFoundException;
    boolean save(Customerdto customerdto) throws SQLException;
    //boolean save(Customerdto customerdto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Customerdto customerdto) throws SQLException;

    Optional<Customer> findNameById(String id) throws SQLException;

    String getNextId() throws SQLException;
}
