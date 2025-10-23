package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Cashierdto;
import lk.ijse.teafactory.dto.Customerdto;
import lk.ijse.teafactory.dto.Deliverydto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface DeliveryBO extends SuperBO {
    boolean save(Deliverydto deliverydto) throws SQLException;
    //boolean save(Customerdto customerdto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Deliverydto deliverydto) throws SQLException;

    List<Deliverydto> getAllDeliveries() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException;

    ArrayList<Deliverydto> getAllDelivery();
}
