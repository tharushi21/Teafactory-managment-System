package lk.ijse.teafactory.dto;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class InventoryDto {
    private String item_id;
    private String tea_type;
    private int quantity;
    private String stock_level;
}
