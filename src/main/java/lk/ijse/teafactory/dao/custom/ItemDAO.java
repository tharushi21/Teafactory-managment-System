package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.Item;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

//public interface ItemDAO extends CrudDAO<Item> {
//List<Item> getAllItems() throws SQLException;
//}
public interface ItemDAO extends CrudDAO<Item> {
    String getLastId() throws SQLException;
    Optional<Item> findById(String id) throws SQLException;
    List<Item> getAllItems() throws SQLException;
}