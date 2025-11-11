package lk.ijse.teafactory.dto.Tm;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InventoryTm {
    private String item_id;
    private String tea_type;
    private int quantity;
    private String stock_level;
}
