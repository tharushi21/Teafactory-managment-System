package lk.ijse.teafactory.dto.Tm;


import lombok.*;

import java.awt.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CartTm {
    private String itemId;
    private String itemName;
    private int cartQty;
    private double unitPrice;
    private double total;
    private Button btnRemove;

    public CartTm(String selectedItemId, String itemName, int cartQty, double itemUnitPrice, double total, javafx.scene.control.Button removeBtn) {
    }
}
