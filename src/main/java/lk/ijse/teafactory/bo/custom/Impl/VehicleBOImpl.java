package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.VehicleBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dao.custom.VehicleDAO;
import lk.ijse.teafactory.dto.Vehicledto;

import java.sql.SQLException;
import java.util.List;

public class VehicleBOImpl implements VehicleBO {
    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final VehicleDAO vehicleDAO = DAOFactory.getInstance().getDAO(DAOTypes.VEHICLE);
    @Override
    public boolean save(Vehicledto vehicledto) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return false;
    }

    @Override
    public boolean update(Vehicledto vehicledto) throws SQLException {
        return false;
    }

    @Override
    public String getNextId() throws SQLException {
        return "";
    }

    @Override
    public List<Vehicledto> getAllVehicles() throws SQLException, ClassNotFoundException {
        return List.of();
    }
}
