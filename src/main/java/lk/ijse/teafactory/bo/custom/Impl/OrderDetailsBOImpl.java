//package lk.ijse.teafactory.bo.custom.Impl;
//
//import lk.ijse.teafactory.bo.custom.OrderDetailBO;
//import lk.ijse.teafactory.bo.util.AttendanceEntityDTOConventer;
//import lk.ijse.teafactory.bo.util.EntityDTOConventer;
//import lk.ijse.teafactory.dao.DAOFactory;
//import lk.ijse.teafactory.dao.DAOTypes;
//import lk.ijse.teafactory.dao.custom.AttendanceDAO;
//import lk.ijse.teafactory.dao.custom.OrderDetailsDAO;
//import lk.ijse.teafactory.dto.OrderDetailsDTO;
//import lk.ijse.teafactory.entity.OrderDetails;
//
//import java.sql.SQLException;
//import java.util.List;
//
//public class OrderDetailBOImpl implements OrderDetailBO {
//
//    private final EntityDTOConventer entityDTOConventer = new EntityDTOConventer();
//    private final OrderDetailsDAO orderDetailsDAO = DAOFactory.getInstance().getDAO(DAOTypes.ORDER_DETAILS);
//    @Override
//    public boolean save(OrderDetailsDTO orderDetailsDTO) throws SQLException {
//        OrderDetails orderDetails = entityDTOConventer.getOrderDetails(orderDetailsDTO);
//        return orderDetailsDAO.save(orderDetails);
//    }
//
//    @Override
//    public boolean delete(String ID) throws Exception {
//        return  orderDetailsDAO.delete(ID);
//    }
//
//    @Override
//    public boolean update(OrderDetailsDTO orderDetailsDTO) throws SQLException {
//        OrderDetails orderDetails = entityDTOConventer.getOrderDetails(orderDetailsDTO);
//        return  orderDetailsDAO.update(orderDetails);
//    }
//
//    @Override
//    public String getNextId() throws SQLException {
//        return "";
//    }
//
//    @Override
//    public List<OrderDetailsDTO> getAllOrderDetails() throws SQLException, ClassNotFoundException {
//        return List.of();
//    }
//
//    @Override
//    public boolean saveOrderDetailsList(List<OrderDetailsDTO> cartList) {
//        return false;
//    }
//}
package lk.ijse.teafactory.bo.custom.Impl;

import lk.ijse.teafactory.bo.custom.OrderDetailBO;
import lk.ijse.teafactory.dao.DAOFactory;
import lk.ijse.teafactory.dao.DAOTypes;
import lk.ijse.teafactory.dao.custom.ItemDAO;
import lk.ijse.teafactory.dao.custom.OrderDetailsDAO;
import lk.ijse.teafactory.dto.OrderDetailsDTO;
import lk.ijse.teafactory.entity.Item;
import lk.ijse.teafactory.entity.OrderDetails;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailsBOImpl implements OrderDetailBO {

    private final OrderDetailsDAO orderDetailsDAO =DAOFactory.getInstance().getDAO(DAOTypes.ORDER_DETAILS);

    private final ItemDAO itemDAO = DAOFactory.getInstance().getDAO(DAOTypes.ITEM);

    @Override
    public boolean save(OrderDetailsDTO orderDetailsDTO) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(String ID) throws Exception {
        return false;
    }

    @Override
    public boolean update(OrderDetailsDTO orderDetailsDTO) throws SQLException {
        return false;
    }

    @Override
    public String getNextId() throws SQLException {
        return "";
    }

    @Override
    public List<OrderDetailsDTO> getAllOrderDetails() throws SQLException, ClassNotFoundException {
        return List.of();
    }

    @Override
    public boolean saveOrderDetailsList(List<OrderDetailsDTO> cartList) throws SQLException {
        for (OrderDetailsDTO dto : cartList) {
            boolean isSaved = orderDetailsDAO.save(new OrderDetails(
                    dto.getOrderId(),
                    dto.getItemId(),
                    dto.getQty(),
                    dto.getUnitPrice()
            ));
            if (!isSaved) {
                return false;
            }

            // Reduce item quantity
            Item item = itemDAO.findById(dto.getItemId()).orElse(null);
            if (item == null) return false;

            item.setQuantity(item.getQuantity() - dto.getQty());
            if (!itemDAO.update(item)) {
                return false;
            }
        }
        return true;
    }
}
