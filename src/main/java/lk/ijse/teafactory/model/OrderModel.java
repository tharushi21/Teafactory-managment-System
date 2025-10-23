package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.db.DBConnection;
import lk.ijse.teafactory.dto.OrderDto;
import lk.ijse.teafactory.dto.OrderDetailsDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderModel {
    private static final OrderDetailsModel orderDetailsModel = new OrderDetailsModel();


//    public static String getNextId() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1");
//        char tableChar = 'O';
//
//        if (resultSet.next()) {
//            String lastId = resultSet.getString(1); // "O004"
//            String lastIdNumberString = lastId.substring(1); // "004"
//            int lastIdNumber = Integer.parseInt(lastIdNumberString); // 4
//            int nextIdNumber = lastIdNumber + 1; // 5
//            return String.format(tableChar + "%03d", nextIdNumber); // "O005"
//        }
//
//        return tableChar + "001";
//    }

    public static boolean placeOrder(OrderDto orderDTO) {
        System.out.println("=== Starting Order Transaction ===");
        System.out.println("Order ID: " + orderDTO.getOrderId());
        System.out.println("Customer ID: " + orderDTO.getCustomerId());
        System.out.println("Order Date: " + orderDTO.getDate());
        System.out.println("Number of Items:"+orderDTO.getCartList().size());

        Connection connection = null;
        try {
            // Get database connection
            connection = DBConnection.getInstance().getConnection();
            System.out.println("Database connection established");

            // Begin transaction by turning off auto-commit
            connection.setAutoCommit(false);
            System.out.println("Transaction Started (auto commit)");

            // Step 1: Save the order to orders table
            System.out.println("Step 1: Saving order header");
            boolean isOrderSaved = saveOrder(connection, orderDTO);
            if (!isOrderSaved) {
                System.out.println("Failed to Save order header");
                connection.rollback();
                System.out.println("Transaction Rollback ");
                return false;
            }
            System.out.println("Order header save successful");

            // Step 2: Save order details to order_details table
            System.out.println("Step 2: Saving order details...");
            boolean isDetailsSaved = saveOrderDetails(connection, orderDTO);
            if (!isDetailsSaved) {
                System.out.println("Failed to Save order details");
                connection.rollback();
                System.out.println("Transaction Rollback ");
                return false;
            }
            System.out.println("Order details save successful");

            // Step 3: Update item quantities in the stock
            System.out.println("Step 4:Updating inventory...");
            boolean isStockUpdated = updateStock(connection, orderDTO);
            if (!isStockUpdated) {
                System.out.println("Failed to update inventory");
                connection.rollback();
                System.out.println("Transaction Rollback ");
                return false;
            }
            System.out.println("Inventory updated successful");

            // If everything is successful, commit the transaction
            connection.commit();
            System.out.println("✓ Transaction committed successfully");
            System.out.println("=== Order Transaction Completed ===");
            return true;

        } catch (Exception e) {
            System.out.println("✗ Exception occurred during transaction: " + e.getMessage());
            e.printStackTrace();
            try {
                // If any error occurs, rollback the transaction
                if (connection != null) {
                    connection.rollback();
                    System.out.println("✗ Transaction rolled back due to exception");
                }
            } catch (SQLException ex) {
                System.out.println("✗ Error during rollback: " + ex.getMessage());
                ex.printStackTrace();
            }
            return false;
        } finally {
            try {
                // Reset auto-commit to default state
                if (connection != null) {
                    connection.setAutoCommit(true);
                    System.out.println("✓ Auto-commit restored");
                }
            } catch (SQLException e) {
                System.out.println("✗ Error restoring auto-commit: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static boolean saveOrder(Connection connection, OrderDto orderDTO) throws SQLException {
        String sql = "INSERT INTO orders(order_id, customer_id, order_date) VALUES(?, ?, ?)";
        System.out.println("Executing SQL: " + sql);
        System.out.println("Parameters: [" + orderDTO.getOrderId() + ", " + orderDTO.getCustomerId() + ", " + orderDTO.getDate() + "]");

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, orderDTO.getOrderId());
            pstm.setString(2, orderDTO.getCustomerId());
            pstm.setDate(3, new java.sql.Date(orderDTO.getDate().getTime()));

//            return pstm.executeUpdate() > 0;
            int rowsAffected = pstm.executeUpdate();
            System.out.println("Rows affected in orders table: " + rowsAffected);
            return rowsAffected > 0;
        }
    }


    private static boolean saveOrderDetails(Connection connection, OrderDto orderDTO) throws SQLException {
        String sql = "INSERT INTO OrderDetails( item_id,order_id, quantity, price) VALUES(?, ?, ?, ?)";
        System.out.println("Executing SQL: " + sql);

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            for (OrderDetailsDTO detail : orderDTO.getCartList()) {
                System.out.println("Inserting order detail: Item=" + detail.getItemId() +
                        ", Order=" + orderDTO.getOrderId() +
                        ", Qty=" + detail.getQty() +
                        ", Price=" + detail.getUnitPrice());
                pstm.setString(1, detail.getItemId());
                pstm.setString(2, orderDTO.getOrderId());

                pstm.setInt(3, detail.getQty());
                pstm.setDouble(4, detail.getUnitPrice());

//                if (pstm.executeUpdate() <= 0) {
                int rowsAffected = pstm.executeUpdate();
                System.out.println("Rows affected for item " + detail.getItemId() + ": " + rowsAffected);

                if (rowsAffected <= 0) {
                    System.out.println("✗ Failed to insert order detail for item: " + detail.getItemId());
                    return false;
                }
            }
            return true;
        }
    }

    private static boolean updateStock(Connection connection, OrderDto orderDTO) throws SQLException {
        String sql = "UPDATE Item SET quantity = quantity - ? WHERE itemId = ?";
        System.out.println("Executing SQL: " + sql);

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            for (OrderDetailsDTO detail : orderDTO.getCartList()) {
                System.out.println("Updating stock for item " + detail.getItemId() +
                        ", reducing quantity by: " + detail.getQty());
                pstm.setInt(1, detail.getQty());
                pstm.setString(2, detail.getItemId());

//                if (pstm.executeUpdate() <= 0) {
                int rowsAffected = pstm.executeUpdate();
                System.out.println("Rows affected for item " + detail.getItemId() + ": " + rowsAffected);

                if (rowsAffected <= 0) {
                    System.out.println("✗ Failed to update stock for item: " + detail.getItemId() +
                            " (item might not exist)");
                    return false;
                }
            }
            return true;
        }
    }

    public static String generateNextOrderId() throws SQLException {
        System.out.println("Generating next order ID...");
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstm.executeQuery();

            if (resultSet.next()) {
                String currentId = resultSet.getString(1);
                String numericPart = currentId.replaceAll("[^0-9]", "");
                int nextNum = Integer.parseInt(numericPart) + 1;
                // return String.format("ORD%04d", nextNum);
                String nextId = String.format("ORD%04d", nextNum);
                System.out.println("Generated order ID: " + nextId + " (last was: " + currentId + ")");
                return nextId;
            }
            System.out.println("No existing orders found, starting with: ORD0001");

            return "ORD0001"; // Default first ID
        }
    }












//    private static final List<OrderDto> orderList = new ArrayList<>();
//
//    public void addOrder(OrderDto order) {
//        orderList.add(order);
//    }
//
//    public double getOrderTotal(String orderId) {
//        double total = 0.0;
//
//        try {
//            ResultSet rs = Crudutil.executeQuery(
//                    "SELECT SUM(price * quantity) AS total FROM OrderDetails WHERE order_id = ?", orderId
//            );
//
//            if (rs.next()) {
//                total = rs.getDouble("total");
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return total;
//    }
//
//    public double getOrderTotalFromDB(String orderId) throws SQLException, ClassNotFoundException {
//        ResultSet rs = Crudutil.executeQuery("SELECT SUM(price * quantity) FROM OrderDetails WHERE order_id = ?", orderId);
//        if (rs.next()) {
//            return rs.getDouble(1);
//        }
//        return 0;
//    }
//
//    public List<String> getAllOrderIds() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT order_id FROM orders");
//        List<String> ids = new ArrayList<>();
//
//        while (resultSet.next()) {
//            ids.add(resultSet.getString(1));
//        }
//
//        return ids;
//    }
//
//    public String findCustomerIdByOrderId(String orderId) throws SQLException, ClassNotFoundException {
//        ResultSet rs = Crudutil.executeQuery("SELECT customer_id FROM orders WHERE order_id = ?", orderId);
//        if (rs.next()) {
//            return rs.getString(1);
//        }
//        return null;
//    }
}
