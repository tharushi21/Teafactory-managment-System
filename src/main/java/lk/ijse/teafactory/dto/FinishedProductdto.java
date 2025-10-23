package lk.ijse.teafactory.dto;

import java.time.LocalDate;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FinishedProductdto {
    private int productId; // INT ID
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;
}
