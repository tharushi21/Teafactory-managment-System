//package lk.ijse.teafactory.dao.custom.impl;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dao.SQLUtil;
//import lk.ijse.teafactory.dao.SuperDAO;
//import lk.ijse.teafactory.dao.custom.ItemDAO;
//import lk.ijse.teafactory.entity.Item;
//
//import java.sql.SQLException;
//import java.util.List;
//import java.util.Optional;
//
//public class ItemDAOImpl implements ItemDAO {
//
//
//    @Override
//    public List<Item> getAll() throws SQLException {
//        return List.of();
//    }
//
//    @Override
//    public String getLastId() throws SQLException {
//        return "";
//    }
//
//    @Override
//    public Optional<Item> findById(String id) throws SQLException {
//        return Optional.empty();
//    }
//
//    @Override
//    public boolean save(Item item) throws SQLException {
//        return SQLUtil.execute(
//                "INSERT INTO Item (itemId, itemName, itemType, unitPrice, quantity) VALUES (?,?,?,?,?)",
//                item.getItemId(),
//                item.getItemName(),
//                item.getItemType(),
//                item.getUnitPrice(),
//                item.getQuantity()
//        );
//    }
//
//    @Override
//    public boolean update(Item item) throws SQLException {
//        return SQLUtil.execute(
//                "UPDATE Item SET itemName = ?, itemType = ?, unitPrice = ?, quantity = ? WHERE itemId = ?",
//                item.getItemName(),
//                item.getItemType(),
//                item.getUnitPrice(),
//                item.getQuantity(),
//                item.getItemId()
//        );
//    }
//
//    @Override
//    public boolean delete(String id) throws SQLException {
//        return SQLUtil.execute(
//                "DELETE FROM Item WHERE itemId = ?",
//                id
//        );
//    }
//
//    @Override
//    public List<String> getNextId() throws SQLException {
//        return List.of();
//    }
//
//    @Override
//    public Optional<Item> findNameById(String id) throws SQLException {
//        return Optional.empty();
//    }
//
//
//    @Override
//    public List<Item> getAllItems() throws SQLException {
//        return List.of();
//    }
//}
package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.ItemDAO;
import lk.ijse.teafactory.entity.Item;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ItemDAOImpl implements ItemDAO {

    @Override
    public List<Item> getAll() throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM Item");
        List<Item> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Item(
                    rst.getString("itemId"),
                    rst.getString("itemName"),
                    rst.getString("itemType"),
                    rst.getDouble("unitPrice"),
                    rst.getInt("quantity")
            ));
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT itemId FROM Item ORDER BY itemId DESC LIMIT 1");
        if (rst.next()) {
            return rst.getString("itemId");
        }
        return null;
    }

    @Override
    public boolean save(Item item) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Item (itemId, itemName, itemType, unitPrice, quantity) VALUES (?,?,?,?,?)",
                item.getItemId(),
                item.getItemName(),
                item.getItemType(),
                item.getUnitPrice(),
                item.getQuantity()
        );
    }

    @Override
    public boolean update(Item item) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Item SET itemName = ?, itemType = ?, unitPrice = ?, quantity = ? WHERE itemId = ?",
                item.getItemName(),
                item.getItemType(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getItemId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute("DELETE FROM Item WHERE itemId = ?", id);
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT itemId FROM Item ORDER BY itemId DESC LIMIT 1");
        List<String> nextId = new ArrayList<>();
        if (rst.next()) {
            String lastId = rst.getString("itemId");
            int nextNumber = Integer.parseInt(lastId.replaceAll("[^0-9]", "")) + 1;
            nextId.add("I" + String.format("%03d", nextNumber));
        } else {
            nextId.add("I001");
        }
        return nextId;
    }

    @Override
    public Optional<Item> findNameById(String id) throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM Item WHERE itemId = ?", id);
        if (rst.next()) {
            return Optional.of(new Item(
                    rst.getString("itemId"),
                    rst.getString("itemName"),
                    rst.getString("itemType"),
                    rst.getDouble("unitPrice"),
                    rst.getInt("quantity")
            ));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Item> findById(String id) throws SQLException {
        ResultSet rst = SQLUtil.execute("SELECT * FROM Item WHERE itemId = ?", id);
        if (rst.next()) {
            return Optional.of(new Item(
                    rst.getString("itemId"),
                    rst.getString("itemName"),
                    rst.getString("itemType"),
                    rst.getDouble("unitPrice"),
                    rst.getInt("quantity")
            ));
        }
        return Optional.empty();
    }

    @Override
    public List<Item> getAllItems() throws SQLException {
        return getAll();
    }
}
