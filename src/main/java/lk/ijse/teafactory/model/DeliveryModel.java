//
//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Deliverydto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class DeliveryModel {
//
//
//    public boolean deleteDelivery(String deliveryId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM delivery WHERE delivery_id = ?",
//                deliveryId
//        );
//    }
//
//
//    public ArrayList<Deliverydto> getAllDelivery() throws SQLException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM delivery");
//        ArrayList<Deliverydto> list = new ArrayList<>();
//
//        while (resultSet.next()) {
//            list.add(new Deliverydto(
//                    resultSet.getString("delivery_id"),
//                    resultSet.getString("order_id"),
//                    resultSet.getDate("delivery_date"),
//                    resultSet.getString("delivery_status"),
//                    resultSet.getString("delivery_address"),
//                    resultSet.getString("contact_number")
//            ));
//        }
//        return list;
//    }
//
//
//    public boolean saveDelivery(Deliverydto deliveryDTO) throws SQLException {
//        String deliveryId = deliveryDTO.getDeliveryId();
//
//        // If no ID provided, generate a new one
//        if (deliveryId == null || deliveryId.trim().isEmpty()) {
//            deliveryId = getNextId();
//        }
//
//        return Crudutil.executeUpdate(
//                "INSERT INTO delivery (delivery_id, order_id, delivery_date, delivery_status, delivery_address, contact_number) VALUES (?,?,?,?,?,?)",
//                deliveryId,
//                deliveryDTO.getOrderId(),
//                deliveryDTO.getDeliveryDate(),
//                deliveryDTO.getDeliveryStatus(),
//                deliveryDTO.getDeliveryAddress(),
//                deliveryDTO.getContactNumber()
//        );
//    }
//
//    public boolean updateDelivery(Deliverydto deliveryDTO) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE delivery SET order_id = ?, delivery_date = ?, delivery_status = ?, delivery_address = ?, contact_number = ? WHERE delivery_id = ?",
//                deliveryDTO.getOrderId(),
//                deliveryDTO.getDeliveryDate(),
//                deliveryDTO.getDeliveryStatus(),
//                deliveryDTO.getDeliveryAddress(),
//                deliveryDTO.getContactNumber(),
//                deliveryDTO.getDeliveryId()
//        );
//    }
//
//
//    public String getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery(
//                "SELECT delivery_id FROM delivery WHERE delivery_id <> '' ORDER BY delivery_id DESC LIMIT 1"
//        );
//        if (rst.next()) {
//            String lastId = rst.getString(1);
//            try {
//                int lastIdNumber = Integer.parseInt(lastId.substring(1));
//                return String.format("D%03d", lastIdNumber + 1);
//            } catch (NumberFormatException e) {
//
//                return "D001";
//            }
//        }
//        return "D001";
//    }
//}
//
