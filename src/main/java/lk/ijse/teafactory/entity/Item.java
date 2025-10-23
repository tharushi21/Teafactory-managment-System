package lk.ijse.teafactory.entity;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Item {
    private String itemId;
    private String itemName;
    private String itemType;
    private double unitPrice;
    private int quantity;
}
