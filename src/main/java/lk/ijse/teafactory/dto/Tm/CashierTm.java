package lk.ijse.teafactory.dto.Tm;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CashierTm {
    private String cashierId;
    private String name;
    private String phone_number ;
    private String shift;
    private double cash_handled;
}
