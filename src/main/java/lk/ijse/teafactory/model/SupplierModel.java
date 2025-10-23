package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.Supplierdto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierModel {

    public boolean saveSupplier(Supplierdto supplier) throws SQLException {
        return Crudutil.executeUpdate(
                "INSERT INTO Supplier (name, contact_person, phone_number,  address) VALUES (?, ?, ?, ?)",
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhoneNumber(),

                supplier.getAddress()
        );
    }

    public boolean updateSupplier(Supplierdto supplier) throws SQLException {
        return Crudutil.executeUpdate(
                "UPDATE Supplier SET name = ?, contact_person = ?, phone_number = ?, address = ? WHERE supplier_id = ?",
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhoneNumber(),
                supplier.getAddress(),
                supplier.getSupplierId()
        );
    }

    public boolean deleteSupplier(int supplierId) throws SQLException {
        return Crudutil.executeUpdate(
                "DELETE FROM Supplier WHERE supplier_id = ?",
                supplierId
        );
    }

    public ArrayList<Supplierdto> getAllSuppliers() throws SQLException, ClassNotFoundException {
        ResultSet rs = Crudutil.executeQuery("SELECT * FROM Supplier");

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
        return list;
    }

    public int getNextId() throws SQLException {
        ResultSet rs = Crudutil.executeQuery("SELECT supplier_id FROM Supplier ORDER BY supplier_id DESC LIMIT 1");
        if (rs.next()) {
            return rs.getInt(1) + 1;
        }
        return 1;
    }
}
