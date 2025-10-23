package lk.ijse.teafactory.entity;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Supplier {
    private int supplierId;
    private String name;
    private String contactPerson;
    private String phoneNumber;

    private String address;
}
