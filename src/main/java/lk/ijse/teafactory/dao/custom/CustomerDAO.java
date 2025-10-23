package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.entity.Customer;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CustomerDAO extends CrudDAO<Customer> {
//    List<Customer> search(String text) throws SQLException;
//    Optional<Customer> findCustomerByNIC(String nic) throws SQLException;
//    boolean exitsCustomerByPhoneNumber(String phoneNumber) throws SQLException;
    Optional<Customer> findNameById(String id) throws SQLException;
    List<Customerdto> getAllCustomer() throws SQLException, ClassNotFoundException;

}
