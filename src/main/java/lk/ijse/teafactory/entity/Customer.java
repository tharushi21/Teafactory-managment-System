package lk.ijse.teafactory.entity;


import lombok.*;

import java.sql.Date;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Customer {
    private String customerId;
    private String firstName;
    private String lastName;
    private String contact;
    private String address;
    private Date date;


}
