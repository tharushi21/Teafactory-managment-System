package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.SupplierBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dao.custom.SupplierDAO;
import lk.ijse.teafactory.dto.StockDto;
import lk.ijse.teafactory.dto.Supplierdto;

import java.sql.SQLException;
import java.util.List;

public class SupplierBOImpl implements SupplierBO {
    private final EntityDTOConventer entityDTOConventer = new  EntityDTOConventer();
    private final SupplierDAO supplierDAO = DAOFactory.getInstance().getDAO(DAOTypes.SUPPLIER);
    @Override
    public boolean save(Supplierdto supplierdto) throws SQLException {
        return false;
    }

    @Override
    public boolean save(StockDto stockDto) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return false;
    }

    @Override
    public boolean update(StockDto stockDto) throws SQLException {
        return false;
    }

    @Override
    public boolean update(Supplierdto supplierdto) throws SQLException {
        return false;
    }

    @Override
    public String getNextId() throws SQLException {
        return "";
    }

    @Override
    public List<StockDto> getAllStock() throws SQLException, ClassNotFoundException {
        return List.of();
    }

    @Override
    public List<Supplierdto> getAllSupplier() throws SQLException, ClassNotFoundException {
        return List.of();
    }
}
