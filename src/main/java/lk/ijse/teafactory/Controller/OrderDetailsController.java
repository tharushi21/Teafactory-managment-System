package lk.ijse.teafactory.Controller;

import lk.ijse.teafactory.bo.BOFactory;
import lk.ijse.teafactory.bo.BOTypes;
import lk.ijse.teafactory.bo.custom.OrderDetailBO;
import lk.ijse.teafactory.dto.OrderDetailsDTO;

import java.sql.SQLException;
import java.util.List;

public class OrderDetailsController {

    private final OrderDetailBO orderDetailsBO =BOFactory.getInstance().getBO(BOTypes.ORDER_DETAILS);

    public boolean saveOrderDetails(List<OrderDetailsDTO> cartList) {
        try {
            return orderDetailsBO.saveOrderDetailsList(cartList);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
