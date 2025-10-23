package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.VehicleDAO;
import lk.ijse.teafactory.dto.Vehicledto;
import lk.ijse.teafactory.entity.Vehicle;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehicleDAOImpl implements VehicleDAO {
    @Override
    public List<Vehicle> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Vehicle");

        ArrayList<Vehicle> list = new ArrayList<>();
        while (resultSet.next()) {
            Vehicle vehicle = new Vehicle(
                    resultSet.getInt("vehicle_id"),
                    resultSet.getString("type"),
                    resultSet.getString("name"),
                    resultSet.getString("license_plate")
            );

            list.add(vehicle);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Vehicle vehicle) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Vehicle (type, name, license_plate) VALUES (?, ?, ?)",
                vehicle.getType(),
                vehicle.getName(),
                vehicle.getLicensePlate()
        );
    }

    @Override
    public boolean update(Vehicle vehicle) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Vehicle SET type = ?, name = ?, license_plate = ? WHERE vehicle_id = ?",
                vehicle.getType(),
                vehicle.getName(),
                vehicle.getLicensePlate(),
                vehicle.getVehicleId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM Vehicle WHERE vehicle_id = ?",
                id
        );
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT vehicle_id FROM Vehicle ORDER BY vehicle_id DESC LIMIT 1");
        if (rs.next()) {
            int lastId = rs.getInt("vehicle_id");
            return List.of(String.valueOf(lastId + 1));
        } else {
            return List.of("1"); // If no records exist, start with ID 1
        }
    }

    @Override
    public Optional<Vehicle> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Vehicle> getAllVehicles() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Vehicle");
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
        return List.of();
    }
}
