package lk.ijse.teafactory.dto.Tm;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class DeliveryTm {
    private String deliveryId;
    private String orderId;
    private java.sql.Date deliveryDate;
    private String deliveryStatus;
    private String deliveryAddress;
    private String contactNumber;
}
