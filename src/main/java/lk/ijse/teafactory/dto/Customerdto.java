package lk.ijse.teafactory.dto;

import lombok.*;

import java.sql.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Customerdto {
    private String customerId;
    private String firstName;
    private String lastName;
    private String contact;
    private String address;
    private Date date;



}

