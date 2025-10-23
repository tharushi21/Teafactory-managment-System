package lk.ijse.teafactory.entity;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {
    private int vehicleId;
    private String type;
    private String name;
    private String licensePlate;
}
