package lk.ijse.teafactory.dto.Tm;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SupplierTm {
    private int supplierId;
    private String name;
    private String contactPerson;
    private String phoneNumber;

    private String address;

}
