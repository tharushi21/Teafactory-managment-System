package lk.ijse.teafactory.dao.custom;

import lk.ijse.teafactory.dao.CrudDAO;
import lk.ijse.teafactory.entity.Cashier;
import lk.ijse.teafactory.entity.FinishedProduct;

import java.sql.SQLException;
import java.util.List;

public interface FinishedProductDAO extends CrudDAO<FinishedProduct> {
    List<FinishedProduct> getAllFinishedProducts() throws SQLException;

}
