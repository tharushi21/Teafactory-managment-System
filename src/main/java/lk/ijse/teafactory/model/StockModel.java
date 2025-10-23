//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.StockDto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class StockModel {
//
//    public boolean saveStock(StockDto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Stock(stock_id, item_id,batch_number, item_name,item_type, quantity, unit_price, total_value, last_updated) " +
//                        "VALUES (?, ?, ?, ?,?, ?, ?, ?)",
//                dto.getStockId(),
//                dto.getItemId(),
//                //dto.getBatchNumber(),
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getQuantity(),
//                dto.getUnitPrice(),
//                dto.getTotalValue(),
//                //  dto.getSupplierName(),
//                dto.getLastUpdated()
//        );
//    }
//
//
//    public boolean updateStock(StockDto dto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Stock SET item_id=?, item_name=?,item_type=?, quantity=?, unit_price=?, total_value=?, last_updated=? WHERE stock_id=?",
//                dto.getItemId(),
//                //dto.getBatchNumber(),
//                dto.getItemName(),
//                dto.getItemType(),
//                dto.getQuantity(),
//                dto.getUnitPrice(),
//                dto.getTotalValue(),
//                //  dto.getSupplierName(),
//
//                dto.getLastUpdated(),
//                dto.getStockId()
//        );
//    }
//
//    public boolean deleteStock(String stockId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Stock WHERE stock_id=?",
//                stockId
//        );
//    }
//
//    public ArrayList<StockDto> getAllStock() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Stock");
//
//        ArrayList<StockDto> list = new ArrayList<>();
//        while (resultSet.next()) {
//            StockDto stockDto = new StockDto(
//                    resultSet.getString("stock_id"),
//                    resultSet.getString("item_id"),
//                    //resultSet.getString("batch_number"),
//                    resultSet.getString("item_name"),
//                    resultSet.getString("item_type"),
//                    resultSet.getInt("quantity"),
//                    resultSet.getDouble("unit_price"),
//                    resultSet.getDouble("total_value"),
//
//                    resultSet.getTimestamp("last_updated")
//            );
//
//            list.add(stockDto);
//        }
//        return list;
//    }
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT stock_id FROM Stock ORDER BY stock_id DESC LIMIT 1");
//        char tableChar = 'S';
//
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            int nextIdNumber = lastIdNumber + 1;
//            return String.format(tableChar + "%03d", nextIdNumber);
//        }
//        return "S001";
//    }
//}
