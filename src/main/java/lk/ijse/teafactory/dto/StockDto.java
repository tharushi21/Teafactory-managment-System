package lk.ijse.teafactory.dto;


import lombok.*;

import java.sql.Timestamp;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StockDto {
    private String stockId;
    private String itemId;
    private String itemName;
    private String itemType;
    private int quantity;
    private double unitPrice;
    private double totalValue;


    private Timestamp lastUpdated;



}
