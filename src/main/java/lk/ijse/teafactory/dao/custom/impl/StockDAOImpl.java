package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.StockDAO;
import lk.ijse.teafactory.dto.StockDto;
import lk.ijse.teafactory.entity.Stock;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StockDAOImpl implements StockDAO {
    @Override
    public List<Stock> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Stock");

        ArrayList<Stock> list = new ArrayList<>();
        while (resultSet.next()) {
            Stock stock = new Stock(
                    resultSet.getString("stock_id"),
                    resultSet.getString("item_id"),
                    //resultSet.getString("batch_number"),
                    resultSet.getString("item_name"),
                    resultSet.getString("item_type"),
                    resultSet.getInt("quantity"),
                    resultSet.getDouble("unit_price"),
                    resultSet.getDouble("total_value"),
                    resultSet.getTimestamp("last_updated")
            );

            list.add(stock);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Stock stock) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Stock(stock_id, item_id, item_name, quantity, unit_price, total_value, last_updated) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?,  NOW())",
                stock.getStockId(),
                stock.getItemId(),
                // dto.getBatchNumber(),
                stock.getItemName(),
                stock.getItemType(),
                stock.getQuantity(),
                stock.getUnitPrice(),
                stock.getTotalValue(),
                //  dto.getSupplierName(),
                stock.getLastUpdated()
        );
    }

    @Override
    public boolean update(Stock stock) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Stock SET item_id=?, item_name=?, quantity=?, unit_price=?, total_value=?, last_updated=NOW() WHERE stock_id=?",
                stock.getItemId(),
                //dto.getBatchNumber(),
                stock.getItemName(),
                stock.getItemType(),
                stock.getQuantity(),
                stock.getUnitPrice(),
                stock.getTotalValue(),
                //  dto.getSupplierName(),
                stock.getStockId(),
                stock.getLastUpdated()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return Crudutil.executeUpdate(
                "DELETE FROM Stock WHERE stock_id=?",
               id
        );
    }

    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT stock_id FROM Stock ORDER BY stock_id DESC LIMIT 1");
        if (resultSet.next()) {
            String lastId = resultSet.getString("stock_id");
            String nextId = String.format("S%03d", Integer.parseInt(lastId.substring(1)) + 1);
            return List.of(nextId);
        }
        return List.of("S001"); // Default ID if no records exist
    }

    @Override
    public Optional<Stock> findNameById(String id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<Stock> getAllStocks() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Stock");

        ArrayList<StockDto> list = new ArrayList<>();
        while (resultSet.next()) {
            StockDto stockDto = new StockDto(
                    resultSet.getString("stock_id"),
                    resultSet.getString("item_id"),
                    //resultSet.getString("batch_number"),
                    resultSet.getString("item_name"),
                    resultSet.getString("item_type"),
                    resultSet.getInt("quantity"),
                    resultSet.getDouble("unit_price"),
                    resultSet.getDouble("total_value"),

                    resultSet.getTimestamp("last_updated")
            );

            list.add(stockDto);
        }
        return List.of();
    }
}
