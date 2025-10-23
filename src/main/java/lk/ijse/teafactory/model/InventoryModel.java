//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.InventoryDto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class InventoryModel {
//
//    public boolean deleteItem(String itemId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM inventory WHERE item_id = ?",
//                itemId
//        );
//    }
//
//    public ArrayList<InventoryDto> getAllItems() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM inventory");
//
//        ArrayList<InventoryDto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            InventoryDto dto = new InventoryDto(
//                    resultSet.getString("item_id"),
//                    resultSet.getString("tea_type"),
//                    resultSet.getInt("quantity"),
//                    resultSet.getString("stock_level")
//            );
//            list.add(dto);
//        }
//        return list;
//    }
//
//    public boolean saveItem(InventoryDto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO inventory VALUES (?, ?, ?, ?)",
//                dto.getItem_id(),
//                dto.getTea_type(),
//                dto.getQuantity(),
//                dto.getStock_level()
//        );
//    }
//
//    public boolean updateItem(InventoryDto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE inventory SET tea_type = ?, quantity = ?, stock_level = ? WHERE item_id = ?",
//                dto.getTea_type(),
//                dto.getQuantity(),
//                dto.getStock_level(),
//                dto.getItem_id()
//        );
//    }
//
//
//
//
//    public String getNextItemId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT item_id FROM inventory ORDER BY item_id DESC LIMIT 1");
//        char prefix = 'I';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String numberPart = lastId.substring(1);
//            int nextNumber = Integer.parseInt(numberPart) + 1;
//            return String.format(prefix + "%03d", nextNumber);
//        } else {
//            return "I001";
//        }
//    }
//}
