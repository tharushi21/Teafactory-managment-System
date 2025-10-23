package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.InventoryBO;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.bo.util.InventoryEntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.CustomerDAO;
import lk.ijse.teafactory.dao.custom.InventoryDAO;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.dto.InventoryDto;
import lk.ijse.teafactory.entity.Customer;
import lk.ijse.teafactory.entity.Inventory;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryBOImpl implements InventoryBO {
    private final InventoryEntityDTOConventer inventoryEntityDTOConventer = new InventoryEntityDTOConventer();
    private final InventoryDAO inventoryDAO = DAOFactory.getInstance().getDAO(DAOTypes.INVENTORY);

    @Override
    public boolean save(InventoryDto inventoryDto) throws SQLException {

        Inventory inventoryEntity = inventoryEntityDTOConventer.getInventory(inventoryDto);
        return inventoryDAO.save(inventoryEntity);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return inventoryDAO.delete(ID);
    }

    @Override
    public boolean update(InventoryDto inventoryDto) throws SQLException {
        Inventory inventoryEntity = inventoryEntityDTOConventer.getInventory(inventoryDto);
        return inventoryDAO.update(inventoryEntity);
    }

    @Override
    public List<InventoryDto> getAllInventory() throws SQLException, ClassNotFoundException {
        List<Inventory> inventories = inventoryDAO.getAll();
        return inventoryEntityDTOConventer.getAllInventory(inventories);
    }

    @Override
    public String getNextId() throws SQLException {
        List<String> nextId = inventoryDAO.getNextId();
        if (nextId.isEmpty()) {
            return "I001"; // Default starting ID
        } else {
            String lastId = nextId.get(0);
            int idNumber = Integer.parseInt(lastId.replace("I", "")) + 1;
            return "I" + String.format("%03d", idNumber);
        }
    }

    @Override
    public ArrayList<InventoryDto> getAllItems() {
        try {
            List<Inventory> inventories = inventoryDAO.getAll();
            return inventoryEntityDTOConventer.getAllItems(inventories);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>(); // Return an empty list in case of an error
        }
    }

    @Override
    public String getNextItemId() {
        try {
            List<String> nextId = inventoryDAO.getNextId();
            if (nextId.isEmpty()) {
                return "I001"; // Default starting ID
            } else {
                String lastId = nextId.get(0);
                int idNumber = Integer.parseInt(lastId.replace("I", "")) + 1;
                return "I" + String.format("%03d", idNumber);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "I001"; // Return default ID in case of an error
        }
    }
}
