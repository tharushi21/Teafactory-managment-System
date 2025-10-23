package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.InventoryDAO;
import lk.ijse.teafactory.dto.InventoryDto;
import lk.ijse.teafactory.entity.Inventory;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventoryDAOImpl  implements InventoryDAO {
    @Override
    public List<Inventory> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM inventory");

        ArrayList<InventoryDto> list = new ArrayList<>();
        while (resultSet.next()) {
            InventoryDto dto = new InventoryDto(
                    resultSet.getString("item_id"),
                    resultSet.getString("tea_type"),
                    resultSet.getInt("quantity"),
                    resultSet.getString("stock_level")
            );
            list.add(dto);
        }
        return List.of();
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Inventory inventory) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO inventory VALUES (?, ?, ?, ?)",
                inventory.getItem_id(),
                inventory.getTea_type(),
                inventory.getQuantity(),
                inventory.getStock_level()
        );
    }

    @Override
    public boolean update(Inventory inventory) throws SQLException {
        return SQLUtil.execute(
                "UPDATE inventory SET tea_type = ?, quantity = ?, stock_level = ? WHERE item_id = ?",
                inventory.getTea_type(),
                inventory.getQuantity(),
                inventory.getStock_level(),
                inventory.getItem_id()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM inventory WHERE item_id = ?",
                id
        );
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT item_id FROM inventory ORDER BY item_id DESC LIMIT 1");
        char prefix = 'I';

        if (rst.next()) {
            String lastId = rst.getString(1);
            String numberPart = lastId.substring(1);
            int nextNumber = Integer.parseInt(numberPart) + 1;
            return List.of(prefix + String.format("%03d", nextNumber));
        } else {
            return List.of(prefix + "001");
        }
    }

    @Override
    public Optional<Inventory> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Inventory> getAllInventory() throws SQLException {
        ResultSet resultSet =SQLUtil.execute("SELECT * FROM inventory");

        ArrayList<Inventory> list = new ArrayList<>();
        while (resultSet.next()) {
            Inventory inventory = new Inventory(
                    resultSet.getString("item_id"),
                    resultSet.getString("tea_type"),
                    resultSet.getInt("quantity"),
                    resultSet.getString("stock_level")
            );
            list.add(inventory);
        }
        return list;
    }
}
