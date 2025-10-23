package lk.ijse.teafactory.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Supplierdto {
    private int supplierId;
    private String name;
    private String contactPerson;
    private String phoneNumber;

    private String address;

}
