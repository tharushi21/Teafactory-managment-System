package lk.ijse.teafactory.dto.Tm;

import lombok.*;

import java.sql.Timestamp;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StockTm {
    private String stockId;
    private String itemId;
    private String itemName;
    private String itemType;
    private int quantity;
    private double unitPrice;
    private double totalValue;
    private Timestamp lastUpdated;



}
