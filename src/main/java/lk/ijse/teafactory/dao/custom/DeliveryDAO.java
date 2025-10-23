package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.Delivery;

import java.sql.SQLException;
import java.util.List;

public interface DeliveryDAO extends CrudDAO<Delivery> {
    List<Delivery> getAllDeliveries() throws SQLException;

}
