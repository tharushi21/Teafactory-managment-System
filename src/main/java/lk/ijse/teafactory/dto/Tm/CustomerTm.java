package lk.ijse.teafactory.dto.Tm;


import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerTm {
    private String customerId;
    private String FirstName;
    private String LastName;
    private String contact;
    private String address;
    private Date date;
}
