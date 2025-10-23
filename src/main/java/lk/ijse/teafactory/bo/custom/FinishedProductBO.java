package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.FinishedProductdto;
import lk.ijse.teafactory.entity.FinishedProduct;

import java.sql.SQLException;
import java.util.List;

public interface FinishedProductBO extends SuperBO {
    boolean save(FinishedProductdto finishedProductdto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(FinishedProductdto finishedProductdto) throws SQLException;
    String getNextId() throws SQLException;
List<FinishedProductdto> getAllFinishedProducts() throws SQLException, ClassNotFoundException;

    List<FinishedProduct> getAll();
}
