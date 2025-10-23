//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.FinishedProductdto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Date;
//import java.util.ArrayList;
//
//public class FinishedProductModel {
//
//    public static boolean save(FinishedProductdto dto) throws SQLException {
//        String sql = "INSERT INTO Finished_Product (product_id, name, batch_number, quantity, expiry_date) VALUES (?,?,?,?,?)";
//        return Crudutil.executeUpdate(sql,
//                dto.getProductId(),
//                dto.getName(),
//                dto.getBatchNumber(),
//                dto.getQuantity(),
//                Date.valueOf(dto.getExpiryDate())
//        );
//    }
//
//    public static boolean update(FinishedProductdto dto) throws SQLException {
//        String sql = "UPDATE Finished_Product SET name=?, batch_number=?, quantity=?, expiry_date=? WHERE product_id=?";
//        return Crudutil.executeUpdate(sql,
//                dto.getName(),
//                dto.getBatchNumber(),
//                dto.getQuantity(),
//                Date.valueOf(dto.getExpiryDate()),
//                dto.getProductId()
//        );
//    }
//
//    public static boolean delete(int productId) throws SQLException {
//        String sql = "DELETE FROM Finished_Product WHERE product_id=?";
//        return Crudutil.executeUpdate(sql, productId);
//    }
//
//    public static ArrayList<FinishedProductdto> getAll() throws SQLException {
//        String sql = "SELECT * FROM Finished_Product";
//        ResultSet rs = Crudutil.executeQuery(sql);
//        ArrayList<FinishedProductdto> list = new ArrayList<>();
//        while (rs.next()) {
//            list.add(new FinishedProductdto(
//                    rs.getInt("product_id"),
//                    rs.getString("name"),
//                    rs.getString("batch_number"),
//                    rs.getInt("quantity"),
//                    rs.getDate("expiry_date").toLocalDate()
//            ));
//        }
//        return list;
//    }
//
//    public String getNextId() throws SQLException {
//        String sql = "SELECT product_id FROM Finished_Product ORDER BY product_id DESC LIMIT 1";
//        ResultSet rs = Crudutil.executeQuery(sql);
//        if (rs.next()) {
//            int lastId = rs.getInt("product_id");
//            return String.valueOf(lastId + 1); // next numeric ID as string
//        }
//        return "1"; // Table empty
//    }
//
//}
