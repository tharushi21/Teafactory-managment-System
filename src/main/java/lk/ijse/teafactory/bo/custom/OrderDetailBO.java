package lk.ijse.teafactory.bo.custom;

import lk.ijse.teafactory.bo.SuperBO;
import lk.ijse.teafactory.dto.Attendancedto;
import lk.ijse.teafactory.dto.OrderDetailsDTO;
import lk.ijse.teafactory.dto.OrderDto;

import java.sql.SQLException;
import java.util.List;

public interface OrderDetailBO extends SuperBO {
    boolean save(OrderDetailsDTO orderDetailsDTO) throws SQLException;
    boolean delete(String ID) throws Exception;
    boolean update(OrderDetailsDTO orderDetailsDTO) throws SQLException;
    String getNextId() throws SQLException;
List<OrderDetailsDTO> getAllOrderDetails() throws SQLException, ClassNotFoundException;

    boolean saveOrderDetailsList(List<OrderDetailsDTO> cartList) throws SQLException;
}
