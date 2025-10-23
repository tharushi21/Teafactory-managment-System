package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.OrderDetails;

import java.sql.SQLException;
import java.util.List;

public interface  OrderDetailsDAO extends CrudDAO<OrderDetails> {
List<OrderDetails> getAllOrderDetails() throws SQLException;
    boolean save(OrderDetails entity) throws SQLException;
    boolean saveAll(List<OrderDetails> detailsList) throws SQLException;
}
