package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.Vehicledto;

import java.sql.SQLException;
import java.util.List;

public interface VehicleBO extends SuperBO {
    boolean save(Vehicledto vehicledto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(Vehicledto vehicledto) throws SQLException;
    String getNextId() throws SQLException;
    List<Vehicledto> getAllVehicles() throws SQLException, ClassNotFoundException;
}
