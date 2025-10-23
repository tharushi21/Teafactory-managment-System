package lk.ijse.teafactory.dto.Tm;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class VehicleTm {
    private int vehicleId;
    private String type;
    private String name;
    private String licensePlate;
}
