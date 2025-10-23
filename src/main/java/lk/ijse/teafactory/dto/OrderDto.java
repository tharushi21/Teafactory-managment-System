package lk.ijse.teafactory.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderDto {
    private String orderId;
    private String customerId;
    private Date Date;

    private ArrayList<OrderDetailsDTO> cartList;
    private List<OrderDetailsDTO> items;


    public OrderDto(String orderId, String selectedCustomerId, java.util.Date date, ArrayList<OrderDetailsDTO> cartList) {
        this.orderId = orderId;
        customerId = selectedCustomerId;

        this.Date = date;
        this.cartList = cartList;
    }
    public double getTotal() {

        return items.stream().mapToDouble(item -> item.getUnitPrice() * item.getQty()).sum();
    }
}
