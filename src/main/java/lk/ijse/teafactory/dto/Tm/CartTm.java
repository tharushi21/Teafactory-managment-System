package lk.ijse.teafactory.dto.Tm;


import javafx.scene.control.Button;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class CartTm {
    private String itemId;
    private String itemName;
    private int cartQty;
    private double unitPrice;
    private double total;
    private Button btnRemove;

//    public CartTm(String itemId, String itemName, int cartQty, double unitPrice, double total, Button btnRemove) {
//        this.itemId = itemId;
//        this.itemName = itemName;
//        this.cartQty = cartQty;
//        this.unitPrice = unitPrice;
//        this.total = total;
//        this.btnRemove = btnRemove;
//    }

    public CartTm(String selectedItemId, String itemName, int cartQty, double itemUnitPrice, double total, javafx.scene.control.Button btnRemove) {
      this.itemId = selectedItemId;
      this.itemName = itemName;
      this.cartQty = cartQty;
      this.unitPrice = itemUnitPrice;
      this.total = total;
       this.btnRemove = btnRemove ;
    }
}
