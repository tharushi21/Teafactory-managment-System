package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.OrderBO;
import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
import lk.ijse.teafactory.bo.util.EntityDTOConventer;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.AttendanceDAO;
import lk.ijse.teafactory.dao.custom.OrderDAO;
import lk.ijse.teafactory.dto.OrderDto;

import java.sql.SQLException;
import java.util.List;

public class OrderBOImpl implements OrderBO {

    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
    private final OrderDAO orderDAO = DAOFactory.getInstance().getDAO(DAOTypes.ORDER);
    @Override
    public boolean save(OrderDto orderDto) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return false;
    }

    @Override
    public boolean update(OrderDto orderDto) throws SQLException {
        return false;
    }

    @Override
    public String getNextId() throws SQLException {
        return "";
    }

    @Override
    public List<OrderDto> getAllOrders() throws SQLException, ClassNotFoundException {
        return List.of();
    }
}
