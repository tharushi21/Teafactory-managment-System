package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.DeliveryDAO;
import lk.ijse.teafactory.dto.Deliverydto;
import lk.ijse.teafactory.entity.Delivery;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DeliveryDAOImpl implements DeliveryDAO {
    @Override
    public List<Delivery> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM delivery");

        ArrayList<Delivery> list = new ArrayList<>();
        while (resultSet.next()) {
            Delivery delivery = new Delivery(
                    resultSet.getString("delivery_id"),
                    resultSet.getString("order_id"),
                    resultSet.getDate("delivery_date"),
                    resultSet.getString("delivery_status"),
                    resultSet.getString("delivery_address"),
                    resultSet.getString("contact_number")
            );
            list.add(delivery);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Delivery delivery) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO delivery (delivery_id, order_id, delivery_date, delivery_status, delivery_address, contact_number) VALUES (?,?,?,?,?,?)",
                delivery.getOrderId(),
                delivery.getDeliveryDate(),
                delivery.getDeliveryStatus(),
                delivery.getDeliveryAddress(),
                delivery.getContactNumber()
        );
    }

    @Override
    public boolean update(Delivery delivery) throws SQLException {
        return SQLUtil.execute(
                "UPDATE delivery SET order_id = ?, delivery_date = ?, delivery_status = ?, delivery_address = ?, contact_number = ? WHERE delivery_id = ?",
                delivery.getOrderId(),
                delivery.getDeliveryDate(),
                delivery.getDeliveryStatus(),
                delivery.getDeliveryAddress(),
                delivery.getContactNumber(),
                delivery.getDeliveryId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM delivery WHERE delivery_id = ?",
                id
        );
    }

    @Override
    public List<String> getNextId() throws SQLException {
        return List.of();
    }

    @Override
    public Optional<Delivery> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Delivery> getAllDeliveries() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM delivery");
        ArrayList<Deliverydto> list = new ArrayList<>();

        while (resultSet.next()) {
            list.add(new Deliverydto(
                    resultSet.getString("delivery_id"),
                    resultSet.getString("order_id"),
                    resultSet.getDate("delivery_date"),
                    resultSet.getString("delivery_status"),
                    resultSet.getString("delivery_address"),
                    resultSet.getString("contact_number")
            ));
        }
        return List.of();
    }
}
