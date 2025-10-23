package lk.ijse.teafactory.dto.Tm;

import java.time.LocalDate;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FinishedProductTm {
    private int productId;
    private String name;
    private String batchNumber;
    private int quantity;
    private LocalDate expiryDate;
}
