package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.FinishedProductBO;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.FinishedProductDAO;
import lk.ijse.teafactory.dto.FinishedProductdto;
import lk.ijse.teafactory.entity.FinishedProduct;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FinishedProductBOImpl implements FinishedProductBO {

    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final FinishedProductDAO finishedProductDAO = DAOFactory.getInstance().getDAO(DAOTypes.FINISHED_PRODUCT);
    @Override
    public boolean save(FinishedProductdto finishedProductdto) throws SQLException {
       FinishedProduct finishedProduct =entityDTOConventer.getFinishedProduct(finishedProductdto);
        return finishedProductDAO.save(finishedProduct);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return finishedProductDAO.delete(ID);
    }

    @Override
    public boolean update(FinishedProductdto finishedProductdto) throws SQLException {
        FinishedProduct finishedProduct = entityDTOConventer.getFinishedProduct(finishedProductdto);
        return finishedProductDAO.update(finishedProduct);
    }

    @Override
    public String getNextId() throws SQLException {
        String lastId = finishedProductDAO.getLastId(); // e.g., "FP002"

        if (lastId == null || lastId.isEmpty()) {
            return "FP001"; // default starting ID
        }

        // Validate prefix
        if (!lastId.startsWith("FP")) {
            throw new IllegalStateException("Invalid FinishedProduct ID format: " + lastId);
        }

        // Extract numeric part safely
        String numericPart = lastId.substring(2); // skip "FP"
        int idNumber;
        try {
            idNumber = Integer.parseInt(numericPart);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("FinishedProduct ID contains non-numeric part: " + lastId);
        }

        idNumber++; // increment
        return "FP" + String.format("%03d", idNumber); // FP001, FP002, ...
    }


    @Override
    public List<FinishedProductdto> getAllFinishedProducts() throws SQLException, ClassNotFoundException {
        List<FinishedProduct> finishedProducts = finishedProductDAO.getAll();
        return entityDTOConventer.getAllFinishedProducts(finishedProducts);
    }

    @Override
    public List<FinishedProduct> getAll() {
        try {
            return finishedProductDAO.getAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
