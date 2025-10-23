package lk.ijse.teafactory.entity;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Cashier {
    private String cashierId;
    private String name;
    private String phone_number ;
    private String shift;
    private double cash_handled;


}
