package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Attendance;
import lk.ijse.teafactory.entity.Cashier;

import java.sql.SQLException;
import java.util.List;

public interface CashierDAO extends CrudDAO<Cashier> {

    List<Cashier> getAllCashiers() throws SQLException;

}
