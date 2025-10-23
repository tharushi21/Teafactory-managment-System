package lk.ijse.teafactory.entity;


import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@AllArgsConstructor // Only all args constructor
public class FinishedProduct {
    private int productId;
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;
}

