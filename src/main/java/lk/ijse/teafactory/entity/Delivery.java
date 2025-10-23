package lk.ijse.teafactory.entity;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Delivery {
    private String deliveryId;
    private String orderId;
    private java.sql.Date deliveryDate;
    private String deliveryStatus;
    private String deliveryAddress;
    private String contactNumber;
}
