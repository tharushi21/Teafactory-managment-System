package lk.ijse.teafactory.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Cashierdto {
    private String cashierId;
    private String name;
    private String phone_number ;
    private String shift;
    private double cash_handled;

}
