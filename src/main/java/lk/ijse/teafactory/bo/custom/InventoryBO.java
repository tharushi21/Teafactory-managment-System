package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Empolyeedto;
import lk.ijse.teafactory.dto.InventoryDto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface InventoryBO extends SuperBO {
    boolean save(InventoryDto inventoryDto) throws SQLException;

    boolean delete(String ID) throws Exception;
    boolean update(InventoryDto inventoryDto) throws SQLException;

List<InventoryDto> getAllInventory() throws SQLException, ClassNotFoundException;
    String getNextId() throws SQLException;

    ArrayList<InventoryDto> getAllItems();

    String getNextItemId();
}
