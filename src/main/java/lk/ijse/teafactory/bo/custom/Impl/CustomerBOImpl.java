package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.CustomerBO;
import lk.ijse.teafactory.bo.exception.DuplicateException;
import lk.ijse.teafactory.bo.exception.NotFoundException;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.CustomerDAO;
import lk.ijse.teafactory.dao.custom.OrderDAO;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerBOImpl implements CustomerBO {

    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final CustomerDAO customerDAO = DAOFactory.getInstance().getDAO(DAOTypes.CUSTOMER);



//    @Override
//    public List<Customerdto> getAllCustomer() throws SQLException, ClassNotFoundException {

    @Override
    public List<Customerdto> getAllCustomers() throws SQLException, ClassNotFoundException {
        List<Customer> customers = customerDAO.getAll();
        List<Customerdto> customerdtos = new ArrayList<>();
        for (Customer customer : customers) {
            customerdtos.add(entityDTOConventer.getAllCustomers(customer));
        }
        return customerdtos;
    }

    ////        List<Customer> customers = customerDAO.getAllCustomer();
////        List<Customerdto> customerdtos = new ArrayList<>();
////        for (Customer customer : customers) {
////           customerdtos.add(EntityDTOConventer.getCustomerdto(customer));
////
////        }
////        return customerdtos;
//    }

    @Override
    public boolean save(Customerdto customerdto) throws SQLException {
        Customer customerEntity = entityDTOConventer.getCustomer(customerdto);
        return customerDAO.save(customerEntity);
    }

    @Override
    public boolean delete(String ID) throws SQLException {

       return  customerDAO.delete(ID);
    }

    @Override
    public boolean update(Customerdto customer) throws SQLException {
        Customer customerEntity = entityDTOConventer.getCustomer(customer);
        return customerDAO.update(customerEntity);

    }

    @Override
    public Optional<Customer> findNameById(String id) throws SQLException {
        Optional<Customer> customer = customerDAO.findNameById(id);
        if (customer.isEmpty()) {
            throw new NotFoundException("Customer not found for ID: " + id);
        }
        return customer;
    }

    @Override
    public String getNextId() throws SQLException {
        String lastId = customerDAO.getLastId(); // e.g., "C002"

        if (lastId == null || lastId.isEmpty()) {
            return "C001"; // start with default ID
        }

        // Make sure it has the proper prefix
        if (!lastId.startsWith("C")) {
            throw new IllegalStateException("Invalid customer ID format: " + lastId);
        }

        // Extract numeric part safely
        String numericPart = lastId.substring(1); // skip the "C"
        int idNumber;
        try {
            idNumber = Integer.parseInt(numericPart);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Customer ID contains non-numeric part: " + lastId);
        }

        idNumber++; // increment
        return "C" + String.format("%03d", idNumber); // C001, C002, ...
    }

}
