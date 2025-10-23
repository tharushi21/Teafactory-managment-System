package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.FinishedProductdto;
import lk.ijse.teafactory.dto.OrderDto;

import java.sql.SQLException;
import java.util.List;

public interface OrderBO extends SuperBO {
    boolean save(OrderDto orderDto) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(OrderDto orderDto) throws SQLException;
    String getNextId() throws SQLException;
    List<OrderDto> getAllOrders() throws SQLException, ClassNotFoundException;
}
