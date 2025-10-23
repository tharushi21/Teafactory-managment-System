package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.CashierBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dao.custom.CashierDAO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Cashierdto;
import lk.ijse.teafactory.entity.Cashier;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CashierBOImpl implements CashierBO {

    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final CashierDAO cashierDAO = DAOFactory.getInstance().getDAO(DAOTypes.CASHIER);
    @Override
    public boolean save(Cashierdto cashierdto) throws SQLException {
        Cashier cashier = entityDTOConventer.getCashier(cashierdto);
        return cashierDAO.save(cashier);
    }

    @Override
    public boolean delete(String ID) throws Exception {
      return  cashierDAO.delete(ID);
    }

    @Override
    public boolean update(Cashierdto cashierdto) throws SQLException {
        Cashier cashier = entityDTOConventer.getCashier(cashierdto);
        return cashierDAO.update(cashier);
    }

    @Override
    public String getNextId() throws SQLException {
        List<String> nextId = cashierDAO.getNextId();
        if (nextId.isEmpty()) {
            return "C001"; // Default starting ID
        } else {
            String lastId = nextId.get(0);
            int idNumber = Integer.parseInt(lastId.replace("C", "")) + 1;
            return "C" + String.format("%03d", idNumber);
        }
    }


    @Override
    public List<Cashierdto> getAllCashier() throws SQLException, ClassNotFoundException {
        List<Cashier> cashiers = cashierDAO.getAll();
        return entityDTOConventer.getAllCashier(cashiers);
    }

    @Override
    public ArrayList<Cashierdto> getAllCashiers() {
        try {
            List<Cashier> cashiers = cashierDAO.getAll();
            return (ArrayList<Cashierdto>) entityDTOConventer.getAllCashier(cashiers);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>(); // Return an empty list in case of an error
        }
    }
}
