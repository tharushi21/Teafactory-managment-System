package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.DeliveryBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dao.custom.DeliveryDAO;
import lk.ijse.teafactory.dto.Deliverydto;
import lk.ijse.teafactory.entity.Delivery;
import lk.ijse.teafactory.entity.Employee;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeliverBOImpl implements DeliveryBO {

    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final DeliveryDAO deliveryDAO = DAOFactory.getInstance().getDAO(DAOTypes.DELIVERY);


    @Override
    public boolean save(Deliverydto deliverydto) throws SQLException {
 Delivery delivery = entityDTOConventer.getDelivery(deliverydto);
        return deliveryDAO.save(delivery);
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return deliveryDAO.delete(ID);
    }

    @Override
    public boolean update(Deliverydto deliverydto) throws SQLException {
        Delivery delivery = entityDTOConventer.getDelivery(deliverydto);
        return deliveryDAO.update(delivery);
    }

    @Override
    public List<Deliverydto> getAllDeliveries() throws SQLException, ClassNotFoundException {
        return List.of();
    }


    @Override
    public String getNextId() throws SQLException {
        List<String> nextId = deliveryDAO.getNextId();
        if (nextId.isEmpty()) {
            return "D001";
        } else {
            String lastId = nextId.get(0);
            int idNumber = Integer.parseInt(lastId.replace("D", "")) + 1;
            return "D" + String.format("%03d", idNumber);
        }
    }

    @Override
    public ArrayList<Deliverydto> getAllDelivery() {
        try {
            List<Delivery> deliveries = deliveryDAO.getAll();
            return entityDTOConventer.getAllDelivery(deliveries);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
