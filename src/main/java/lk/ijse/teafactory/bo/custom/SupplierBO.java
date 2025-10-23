package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Supplierdto;

import java.sql.SQLException;
import java.util.List;

public interface SupplierBO extends StockBO{
    boolean save(Supplierdto supplierdto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Supplierdto supplierdto) throws SQLException;
    String getNextId() throws SQLException;
    List<Supplierdto> getAllSupplier() throws SQLException, ClassNotFoundException;
}
