package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.OrderDetailsDAO;
import lk.ijse.teafactory.entity.OrderDetails;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class OrderDetailDAOImpl implements OrderDetailsDAO {

    @Override
    public List<OrderDetails> getAllOrderDetails() {
        // Implementation for fetching all order details from the database
        return null; // Replace with actual implementation
    }

    @Override
    public List<OrderDetails> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(OrderDetails entity) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO OrderDetails (item_id, order_id, quantity, price) VALUES (?,?,?,?)",
                entity.getItemId(),
                entity.getOrderId(),
                entity.getQty(),
                entity.getUnitPrice()
        );
    }

    @Override
    public boolean update(OrderDetails orderDetails) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return false;
    }

    @Override
    public List<String> getNextId() throws SQLException {
        return List.of();
    }

    @Override
    public Optional<OrderDetails> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public boolean saveAll(List<OrderDetails> detailsList) throws SQLException {
        for (OrderDetails details : detailsList) {
            if (!save(details)) {
                return false;
            }
        }
        return true;
    }

}
