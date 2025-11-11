//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Vehicledto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class VehicleModel {
//
//    public boolean saveVehicle(Vehicledto vehicleDto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Vehicle (type, name, license_plate) VALUES (?, ?, ?)",
//                vehicleDto.getType(),
//                vehicleDto.getName(),
//                vehicleDto.getLicensePlate()
//        );
//    }
//
//    public boolean updateVehicle(Vehicledto vehicleDto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Vehicle SET type = ?, name = ?, license_plate = ? WHERE vehicle_id = ?",
//                vehicleDto.getType(),
//                vehicleDto.getName(),
//                vehicleDto.getLicensePlate(),
//                vehicleDto.getVehicleId()
//        );
//    }
//
//    public boolean deleteVehicle(int vehicleId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Vehicle WHERE vehicle_id = ?",
//                vehicleId
//        );
//    }
//
//    public ArrayList<Vehicledto> getAllVehicles() throws SQLException, ClassNotFoundException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Vehicle");
//        ArrayList<Vehicledto> list = new ArrayList<>();
//        while (resultSet.next()) {
//           Vehicledto vehicleDto = new Vehicledto(
//                    resultSet.getInt("vehicle_id"),
//                    resultSet.getString("type"),
//                    resultSet.getString("name"),
//                    resultSet.getString("license_plate")
//            );
//            list.add(vehicleDto);
//        }
//        return list;
//    }
//
//    public int getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT vehicle_id FROM Vehicle ORDER BY vehicle_id DESC LIMIT 1");
//
//        if (rst.next()) {
//            return rst.getInt(1) + 1;
//        }
//        return 1;
//    }
//}
//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory.Util.Crudutil;
//import lk.ijse.teafactory.dto.Vehicledto;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class VehicleModel {
//
//    /**
//     * Save a new vehicle.
//     * Since vehicle_id is AUTO_INCREMENT, we don't pass it in the INSERT query.
//     */
//    public boolean saveVehicle(Vehicledto vehicleDto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "INSERT INTO Vehicle (type, name, license_plate) VALUES (?, ?, ?)",
//                vehicleDto.getType(),
//                vehicleDto.getName(),
//                vehicleDto.getLicensePlate()
//        );
//    }
//
//    /**
//     * Update an existing vehicle by ID.
//     */
//    public boolean updateVehicle(Vehicledto vehicleDto) throws SQLException {
//        return Crudutil.executeUpdate(
//                "UPDATE Vehicle SET type = ?, name = ?, license_plate = ? WHERE vehicle_id = ?",
//                vehicleDto.getType(),
//                vehicleDto.getName(),
//                vehicleDto.getLicensePlate(),
//                vehicleDto.getVehicleId()
//        );
//    }
//
//    /**
//     * Delete a vehicle by ID.
//     */
//    public boolean deleteVehicle(int vehicleId) throws SQLException {
//        return Crudutil.executeUpdate(
//                "DELETE FROM Vehicle WHERE vehicle_id = ?",
//                vehicleId
//        );
//    }
//
//    /**
//     * Get all vehicles from the database.
//     */
//    public ArrayList<Vehicledto> getAllVehicles() throws SQLException {
//        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Vehicle");
//        ArrayList<Vehicledto> list = new ArrayList<>();
//
//        while (resultSet.next()) {
//            Vehicledto vehicleDto = new Vehicledto(
//                    resultSet.getInt("vehicle_id"),
//                    resultSet.getString("type"),
//                    resultSet.getString("name"),
//                    resultSet.getString("license_plate")
//            );
//            list.add(vehicleDto);
//        }
//        return list;
//    }
//
//    /**
//     * Get the next AUTO_INCREMENT ID (for display purposes).
//     */
//    public int getNextId() throws SQLException {
//        ResultSet rst = Crudutil.executeQuery("SELECT AUTO_INCREMENT FROM information_schema.TABLES WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'Vehicle'");
//        if (rst.next()) {
//            return rst.getInt(1);
//        }
//        return 1;
//    }
//}
package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Vehicledto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VehicleModel {

    /**
     * Save a new vehicle.
     * Since vehicle_id is AUTO_INCREMENT, it is not included in the INSERT statement.
     */
    public boolean saveVehicle(Vehicledto vehicleDto) throws SQLException {
        return Crudutil.executeUpdate(
                "INSERT INTO Vehicle (type, name, license_plate) VALUES (?, ?, ?)",
                vehicleDto.getType(),
                vehicleDto.getName(),
                vehicleDto.getLicensePlate()
        );
    }

    /**
     * Update an existing vehicle by ID.
     */
    public boolean updateVehicle(Vehicledto vehicleDto) throws SQLException {
        return Crudutil.executeUpdate(
                "UPDATE Vehicle SET type = ?, name = ?, license_plate = ? WHERE vehicle_id = ?",
                vehicleDto.getType(),
                vehicleDto.getName(),
                vehicleDto.getLicensePlate(),
                vehicleDto.getVehicleId()
        );
    }

    /**
     * Delete a vehicle by ID.
     */
    public boolean deleteVehicle(int vehicleId) throws SQLException {
        return Crudutil.executeUpdate(
                "DELETE FROM Vehicle WHERE vehicle_id = ?",
                vehicleId
        );
    }

    /**
     * Retrieve all vehicles from the database.
     */
    public ArrayList<Vehicledto> getAllVehicles() throws SQLException {
        ResultSet resultSet = Crudutil.executeQuery("SELECT * FROM Vehicle");
        ArrayList<Vehicledto> list = new ArrayList<>();

        while (resultSet.next()) {
            Vehicledto vehicleDto = new Vehicledto(
                    resultSet.getInt("vehicle_id"),
                    resultSet.getString("type"),
                    resultSet.getString("name"),
                    resultSet.getString("license_plate")
            );
            list.add(vehicleDto);
        }
        return list;
    }

    /**
     * Get the next AUTO_INCREMENT value for Vehicle table (for display or info purposes).
     */
    public int getNextId() throws SQLException {
        ResultSet rst = Crudutil.executeQuery(
                "SELECT AUTO_INCREMENT FROM information_schema.TABLES " +
                        "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'Vehicle'"
        );
        if (rst.next()) {
            return rst.getInt(1);
        }
        return 1;
    }
}
