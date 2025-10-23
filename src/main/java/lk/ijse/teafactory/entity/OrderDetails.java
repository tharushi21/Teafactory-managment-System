package lk.ijse.teafactory.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetails {
    private String orderId;
    private String itemId;
    private  int qty;
    private Double unitPrice;
}
