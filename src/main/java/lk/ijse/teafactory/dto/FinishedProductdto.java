package lk.ijse.teafactory.dto;

import java.time.LocalDate;
import java.util.Date;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class FinishedProductdto {
    private int productId;
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;
}
