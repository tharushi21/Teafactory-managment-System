package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.custom.FinishedProductDAO;
import lk.ijse.teafactory.entity.FinishedProduct;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FinishedProductDAOImpl implements FinishedProductDAO {

    @Override
    public List<FinishedProduct> getAllFinishedProducts() throws SQLException {
        String sql = "SELECT * FROM Finished_Product";
        ResultSet rs = Crudutil.executeQuery(sql);
        List<FinishedProduct> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new FinishedProduct(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("batch_number"),
                    rs.getInt("quantity"),
                    rs.getDate("expiry_date").toLocalDate()
            ));
        }
        return list;
    }

    @Override
    public List<FinishedProduct> getAll() throws SQLException {
        return getAllFinishedProducts();
    }

    @Override
    public String getLastId() throws SQLException {
        String sql = "SELECT product_id FROM Finished_Product ORDER BY product_id DESC LIMIT 1";
        ResultSet rs = Crudutil.executeQuery(sql);
        if (rs.next()) {
            return rs.getString("product_id");
        }
        return null;
    }

    @Override
    public List<String> getNextId() throws SQLException {
        String lastId = getLastId();
        if (lastId == null) {
            return List.of("FP001");
        } else {
            int number = Integer.parseInt(lastId.replace("FP", ""));
            number++;
            return List.of("FP" + String.format("%03d", number));
        }
    }


    @Override
    public boolean save(FinishedProduct finishedProduct) throws SQLException {
        String sql = "INSERT INTO Finished_Product (product_id, name, batch_number, quantity, expiry_date) VALUES (?,?,?,?,?)";
        return Crudutil.executeUpdate(sql,
                finishedProduct.getProductId(),
                finishedProduct.getName(),
                finishedProduct.getBatchNumber(),
                finishedProduct.getQuantity(),
                Date.valueOf(finishedProduct.getExpiryDate())
        );
    }

    @Override
    public boolean update(FinishedProduct finishedProduct) throws SQLException {
        String sql = "UPDATE Finished_Product SET name=?, batch_number=?, quantity=?, expiry_date=? WHERE product_id=?";
        return Crudutil.executeUpdate(sql,
                finishedProduct.getName(),
                finishedProduct.getBatchNumber(),
                finishedProduct.getQuantity(),
                Date.valueOf(finishedProduct.getExpiryDate()),
                finishedProduct.getProductId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Finished_Product WHERE product_id=?";
        return Crudutil.executeUpdate(sql, id);
    }

    @Override
    public Optional<FinishedProduct> findNameById(String id) throws SQLException {
        String sql = "SELECT * FROM Finished_Product WHERE product_id=?";
        ResultSet rs = Crudutil.executeQuery(sql, id);
        if (rs.next()) {
            FinishedProduct product = new FinishedProduct(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("batch_number"),
                    rs.getInt("quantity"),
                    rs.getDate("expiry_date").toLocalDate()
            );
            return Optional.of(product);
        }
        return Optional.empty();
    }
}
