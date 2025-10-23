package lk.ijse.teafactory.dao.custom;

import com.mysql.cj.x.protobuf.MysqlxCrud;
import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderDAO extends CrudDAO<MysqlxCrud.Order> {
    List<Order> getAllOrders() throws SQLException;

}
