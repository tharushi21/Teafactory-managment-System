package lk.ijse.teafactory.entity;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {
    private String item_id;
    private String tea_type;
    private int quantity;
    private String stock_level;
}
