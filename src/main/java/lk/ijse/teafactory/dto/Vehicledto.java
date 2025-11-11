package lk.ijse.teafactory.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Vehicledto {
    private int vehicleId;
    private String type;
    private String name;
    private String licensePlate;

    public Vehicledto(String vehicleId, String name, String type, String licensePlate) {
    }
}
