package lk.ijse.teafactory.dto.Tm;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ItemTm {
   private String itemId;
   private String itemName;
   private String itemType;
   private double unitPrice;
   private int quantity;


}
