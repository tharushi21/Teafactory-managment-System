package lk.ijse.teafactory.model;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dto.FinishedProductdto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class FinishedProductModel {

    public static boolean save(FinishedProductdto dto) throws SQLException {
        String sql = "INSERT INTO Finished_Product VALUES (?,?,?,?,?)";
        return Crudutil.executeUpdate(sql,
                dto.getProductId(),
                dto.getName(),
                dto.getBatchNumber(),
                dto.getQuantity(),
                dto.getExpiryDate());
    }

    public static boolean update(FinishedProductdto dto) throws SQLException {
        String sql = "UPDATE Finished_Product SET name=?, batch_number=?, quantity=?, expiry_date=? WHERE product_id=?";
        return Crudutil.executeUpdate(sql,
                dto.getName(),
                dto.getBatchNumber(),
                dto.getQuantity(),
                dto.getExpiryDate(),
                dto.getProductId());
    }

    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Finished_Product WHERE product_id=?";
        return Crudutil.executeUpdate(sql, id);
    }

    public static ArrayList<FinishedProductdto> getAll() throws SQLException {
        String sql = "SELECT * FROM Finished_Product";
        ResultSet rs = Crudutil.executeQuery(sql);
        ArrayList<FinishedProductdto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new FinishedProductdto(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("batch_number"),
                    rs.getInt("quantity"),
                    rs.getDate("expiry_date").toLocalDate()
            ));
        }
        return list;
    }
}