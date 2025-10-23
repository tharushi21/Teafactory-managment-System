package lk.ijse.teafactory.entity;

import lk.ijse.teafactory.dto.OrderDetailsDTO;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor

public class Order {
    private String orderId;
    private String customerId;
    private Date Date;

    private ArrayList<OrderDetailsDTO> cartList;
    private List<OrderDetailsDTO> items;


    public void OrderDto(String orderId, String selectedCustomerId, Date date, ArrayList<OrderDetailsDTO> cartList) {
        this.orderId = orderId;
        customerId = selectedCustomerId;

        this.Date = date;
        this.cartList = cartList;
    }
    public double getTotal() {

        return items.stream().mapToDouble(item -> item.getUnitPrice() * item.getQty()).sum();
    }
}
