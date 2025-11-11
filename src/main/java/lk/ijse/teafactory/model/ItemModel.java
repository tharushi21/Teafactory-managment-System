package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Itemdto;
import lk.ijse.teafactory.dto.OrderDetailsDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemModel {

    public static boolean reduceQty(OrderDetailsDTO orderItemDto) {
        try {
            return Crudutil.executeUpdate(
                    "UPDATE Item SET quantity = quantity - ? WHERE itemId = ?",
                    orderItemDto.getQty(),
                    orderItemDto.getItemId()
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Itemdto findById(String selectedId) throws SQLException {
        ResultSet rst = Crudutil.executeQuery("SELECT * FROM Item WHERE itemId = ?", selectedId);
        if (rst.next()) {
            return new Itemdto(
                    rst.getString("itemId"),
                    rst.getString("itemName"),
                    rst.getString("itemType"),
                    rst.getDouble("unitPrice"),
                    rst.getInt("quantity")
            );
        }
        return null;
    }

    public static ArrayList<String> getAllItemIds() throws SQLException {
        ResultSet rst = Crudutil.executeQuery("SELECT itemId FROM Item");
        ArrayList<String> idList = new ArrayList<>();

        while (rst.next()) {
            idList.add(rst.getString("itemId"));
        }

        return idList;
    }

    public boolean saveItem(Itemdto dto) throws SQLException {
        return Crudutil.executeUpdate(
                "INSERT INTO Item (itemId, itemName, itemType, unitPrice, quantity) VALUES (?,?,?,?,?)",
                dto.getItemId(),
                dto.getItemName(),
                dto.getItemType(),
                dto.getUnitPrice(),
                dto.getQuantity()
        );
    }

    public boolean updateItem(Itemdto dto) throws SQLException {
        return Crudutil.executeUpdate(
                "UPDATE Item SET itemName = ?, itemType = ?, unitPrice = ?, quantity = ? WHERE itemId = ?",
                dto.getItemName(),
                dto.getItemType(),
                dto.getUnitPrice(),
                dto.getQuantity(),
                dto.getItemId()
        );
    }

    public boolean deleteItem(String itemId) throws SQLException {
        return Crudutil.executeUpdate(
                "DELETE FROM Item WHERE itemId = ?",
                itemId
        );
    }

    public ArrayList<Itemdto> getAllitem() {
        ArrayList<Itemdto> list = new ArrayList<>();
        try {
            ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Item");
            while (resultSet.next()) {
                Itemdto item = new Itemdto(
                        resultSet.getString("itemId"),
                        resultSet.getString("itemName"),
                        resultSet.getString("itemType"),
                        resultSet.getDouble("unitPrice"),
                        resultSet.getInt("quantity")
                );
                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public String getNextId() {
        try {
            ResultSet resultSet = Crudutil.executeQuery("SELECT itemId FROM Item ORDER BY itemId DESC LIMIT 1");
            if (resultSet.next()) {
                String lastId = resultSet.getString("itemId");
                int numericPart = Integer.parseInt(lastId.substring(1));
                int nextId = numericPart + 1;
                return String.format("I%03d", nextId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "I001";
    }
//    public static boolean reduceQty(OrderDetailsDTO orderItemDto) {
//        return false;
//    }
//
//    public static Itemdto findById(String selectedId) throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT * FROM item WHERE item_id = ?", selectedId);
//        if (rst.next()) {
//            return new Itemdto(
//                    rst.getString("item_id"),
//                    rst.getString("item_name"),
//                    rst.getString("item_type"),
//                    rst.getDouble("unit_price"),
//                    rst.getInt("quantity")
//            );
//        }
//        return null;
//    }
//
//    public static ArrayList<String> getAllItemIds() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT item_id FROM Item");
//        ArrayList<String> idList = new ArrayList<>();
//
//        while (rst.next()) {
//            idList.add(rst.getString("item_id"));
//        }
//
//        return idList;
//    }
//
//    public boolean saveItem(Itemdto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Item (itemId, itemName, itemType, unitPrice, quantity) VALUES (?,?,?,?,?)",
//                dto.getItemId(),
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getUnitPrice(),
//                dto.getQuantity()
//        );
//    }
//
//    public boolean updateItem(Itemdto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Item SET itemName = ?, itemType = ?, unitPrice = ?, quantity = ? WHERE itemId = ?",
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getUnitPrice(),
//                dto.getQuantity(),
//                dto.getItemId()
//        );
//    }
//
//    public boolean deleteItem(String itemId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Item WHERE itemId = ?",
//                itemId
//        );
//    }
//
//    public ArrayList<Itemdto> getAllitem() {
//        ArrayList<Itemdto> list = new ArrayList<>();
//        try {
//            ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Item");
//            while (resultSet.next()) {
//                Itemdto item = new Itemdto(
//                        resultSet.getString("itemId"),
//                        resultSet.getString("itemName"),
//                        resultSet.getString("itemType"),
//                        resultSet.getDouble("unitPrice"),
//                        resultSet.getInt("quantity")
//                );
//                list.add(item);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    public String getNextId() {
//        try {
//            ResultSet resultSet = Crudutil.executeQuery("SELECT itemId FROM Item ORDER BY itemId DESC LIMIT 1");
//            if (resultSet.next()) {
//                String lastId = resultSet.getString("itemId");
//                int numericPart = Integer.parseInt(lastId.substring(1));
//                int nextId = numericPart + 1;
//                return String.format("I%03d", nextId);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return "I001";
//    }

//    public static boolean reduceQty(OrderDetailsDTO orderItemDto) {
//return false;
//    }
//
//    public static Itemdto findById(String selectedId) throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT * FROM Item WHERE itemId = ?", selectedId);
//        if (rst.next()) {
//            return new Itemdto(
//                    rst.getString("itemId"),
//                    rst.getString("itemName"),
//                    rst.getString("itemPrice"),
//                    rst.getDouble(" unitPrice"),
//                    rst.getInt("quantity")
//            );
//        }
//        return null;
//    }
//
//    public static ArrayList<Itemdto> getAllItemIds() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("select * from Item");
//        ArrayList<Itemdto> list = new ArrayList<>();
//        while (rst.next()) {
//            Itemdto itemDto = new Itemdto(
//                    rst.getString(1),
//                    rst.getString(2),
//                    rst.getString(3),
//                    rst.getDouble(4),
//                    rst.getInt(5)
//            );
//
//            list.add(itemDto);
//        }
//        return list;
//    }
//
//    public boolean saveItem(Itemdto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Item (itemId, itemName, itemType, unitPrice, quantity) VALUES (?,?,?,?,?)",
//                dto.getItemId(),
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getUnitPrice(),
//                dto.getQuantity()
//        );
//    }
//
//    public boolean updateItem(Itemdto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Item SET itemName = ?, itemType = ?, unitPrice = ?, quantity = ? WHERE itemId = ?",
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getUnitPrice(),
//                dto.getQuantity(),
//                dto.getItemId()
//        );
//    }
//
//    public boolean deleteItem(String itemId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Item WHERE itemId = ?",
//                itemId
//        );
//    }
//
//    public ArrayList<Itemdto> getAllitem() {
//        ArrayList<Itemdto> list = new ArrayList<>();
//        try {
//            ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Item");
//            while (resultSet.next()) {
//                Itemdto item = new Itemdto(
//                        resultSet.getString("itemId"),
//                        resultSet.getString("itemName"),
//                        resultSet.getString("itemType"),
//                        resultSet.getDouble("unitPrice"),
//                        resultSet.getInt("quantity")
//                );
//                list.add(item);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }
//
//    public String getNextId() {
//        try {
//            ResultSet resultSet = Crudutil.executeQuery("SELECT itemId FROM Item ORDER BY itemId DESC LIMIT 1");
//            if (resultSet.next()) {
//                String lastId = resultSet.getString("itemId");
//                int numericPart = Integer.parseInt(lastId.substring(1));
//                int nextId = numericPart + 1;
//                return String.format("I%03d", nextId);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return "I001";
//    }
}
