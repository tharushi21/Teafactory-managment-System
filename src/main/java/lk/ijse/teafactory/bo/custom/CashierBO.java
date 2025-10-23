package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Cashierdto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface CashierBO extends SuperBO {
    boolean save(Cashierdto cashierdto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Cashierdto cashierdto) throws SQLException;
    String getNextId() throws SQLException;
    List<Cashierdto> getAllCashier() throws SQLException, ClassNotFoundException;

    ArrayList<Cashierdto> getAllCashiers();
}
