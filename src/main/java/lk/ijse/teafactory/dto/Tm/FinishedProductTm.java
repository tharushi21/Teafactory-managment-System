package lk.ijse.teafactory.dto.Tm;

import java.util.Date;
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
    private Date expiryDate;
}
