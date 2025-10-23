package lk.ijse.teafactory.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Deliverydto {
    private String deliveryId;
    private String orderId;
    private java.sql.Date deliveryDate;
    private String deliveryStatus;
    private String deliveryAddress;
    private String contactNumber;
}
