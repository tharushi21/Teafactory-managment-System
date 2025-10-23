package lk.ijse.teafactory.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Itemdto {
    private String itemId;
    private String itemName;
    private String itemType;
    private double unitPrice;
    private int quantity;

    public Itemdto(String string, String string1, double aDouble, int anInt) {
        itemId = string;
        itemName = string1;
        itemType = string;
        unitPrice = aDouble;
        quantity = anInt;
    }
}
