package lk.ijse.teafactory.entity;


import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Stock {
    private String stockId;
    private String itemId;
    private String itemName;
    private String itemType;
    private int quantity;
    private double unitPrice;
    private double totalValue;


    private Timestamp lastUpdated;

}
