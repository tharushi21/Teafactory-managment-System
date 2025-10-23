package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.OrderDetailsDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDetailsModel {
    public boolean saveOrderDetailsList(ArrayList<OrderDetailsDTO> cartList) throws SQLException, ClassNotFoundException {
        for (OrderDetailsDTO orderItemDto : cartList) {
            boolean isDetailsSave = saveOrderDetails(orderItemDto);
            if (!isDetailsSave) {
                return false;
            }
            boolean isUpdated = ItemModel.reduceQty(orderItemDto);
            if (!isUpdated) {
                return false;
            }
        }
        return true;
    }

    private boolean saveOrderDetails(OrderDetailsDTO orderItemDto) throws SQLException, ClassNotFoundException {
        return Crudutil.executeUpdate(
                "INSERT INTO OrderDetails VALUES (?,?,?,?)",
                orderItemDto.getOrderId(),
                orderItemDto.getItemId(),
                orderItemDto.getQty(),
                orderItemDto.getUnitPrice()
        );
    }

}
