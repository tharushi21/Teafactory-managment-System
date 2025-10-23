package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.SupplierDAO;
import lk.ijse.teafactory.dto.Supplierdto;
import lk.ijse.teafactory.entity.Supplier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SupplierDAOImpl implements SupplierDAO {
    @Override
    public List<Supplier> getAll() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT * FROM Supplier");

        ArrayList<Supplier> list = new ArrayList<>();
        while (rs.next()) {
            Supplier supplier = new Supplier(
                    rs.getInt("supplier_id"),
                    rs.getString("name"),
                    rs.getString("contact_person"),
                    rs.getString("phone_number"),
                    rs.getString("address")
            );
            list.add(supplier);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Supplier supplier) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Supplier (name, contact_person, phone_number,  address) VALUES (?, ?, ?, ?)",
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhoneNumber(),

                supplier.getAddress()
        );
    }

    @Override
    public boolean update(Supplier supplier) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Supplier SET name = ?, contact_person = ?, phone_number = ?, address = ? WHERE supplier_id = ?",
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhoneNumber(),
                supplier.getAddress(),
                supplier.getSupplierId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM Supplier WHERE supplier_id = ?",
                id
        );
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT supplier_id FROM Supplier ORDER BY supplier_id DESC LIMIT 1");
        if (rs.next()) {
            int nextId = rs.getInt("supplier_id") + 1;
            return List.of(String.valueOf(nextId));
        } else {
            return List.of("1"); // If no suppliers exist, start with ID 1
        }
    }

    @Override
    public Optional<Supplier> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Supplier> getAllSuppliers() throws SQLException {
        ResultSet rs = SQLUtil.execute("SELECT * FROM Supplier");

        ArrayList<Supplierdto> list = new ArrayList<>();
        while (rs.next()) {
            Supplierdto supplier = new Supplierdto(
                    rs.getInt("supplier_id"),
                    rs.getString("name"),
                    rs.getString("contact_person"),
                    rs.getString("phone_number"),
                    rs.getString("address")
            );
            list.add(supplier);
        }
        return List.of();
    }
}
