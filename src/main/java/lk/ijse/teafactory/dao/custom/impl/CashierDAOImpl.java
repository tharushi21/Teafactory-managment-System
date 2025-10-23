package lk.ijse.teafactory.dao.custom.impl;

import lk.ijse.teafactory.Util.Crudutil;
import lk.ijse.teafactory.dao.SQLUtil;
import lk.ijse.teafactory.dao.custom.CashierDAO;
import lk.ijse.teafactory.dto.Cashierdto;
import lk.ijse.teafactory.entity.Cashier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CashierDAOImpl implements CashierDAO {
    @Override
    public List<Cashier> getAllCashiers() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Cashier");

        ArrayList<Cashierdto> list = new ArrayList<>();
        while (resultSet.next()) {
            Cashierdto cashierdto = new Cashierdto(
                    resultSet.getString("cashier_id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone_number"),
                    resultSet.getString("shift"),
                    resultSet.getDouble("cash_handled")
            );
            list.add(cashierdto);
        }
        return List.of();
    }

    @Override
    public List<Cashier> getAll() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT * FROM Cashier");
        ArrayList<Cashier> list = new ArrayList<>();
        while (resultSet.next()) {
            Cashier cashier = new Cashier(
                    resultSet.getString("cashier_id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone_number"),
                    resultSet.getString("shift"),
                    resultSet.getDouble("cash_handled")
            );
            list.add(cashier);
        }
        return list;
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(Cashier cashier) throws SQLException {
        return SQLUtil.execute(
                "INSERT INTO Cashier VALUES (?,?,?,?,?)",
                cashier.getCashierId(),
                cashier.getName(),
                cashier.getPhone_number(),
                cashier.getShift(),
                cashier.getCash_handled()
        );
    }

    @Override
    public boolean update(Cashier cashier) throws SQLException {
        return SQLUtil.execute(
                "UPDATE Cashier SET name = ?, phone_number = ?, shift = ?, cash_handled = ? WHERE cashier_id = ?",
                cashier.getName(),
                cashier.getPhone_number(),
                cashier.getShift(),
                cashier.getCash_handled(),
                cashier.getCashierId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return SQLUtil.execute(
                "DELETE FROM Cashier WHERE cashier_id = ?",
                id
        );
    }


    @Override
    public List<String> getNextId() throws SQLException {
        ResultSet resultSet = SQLUtil.execute("SELECT cashier_id FROM Cashier ORDER BY cashier_id DESC LIMIT 1");
        if (resultSet.next()) {
            String lastId = resultSet.getString("cashier_id");
            // DB එකේ format එක "C001" නම්:
            int nextId = Integer.parseInt(lastId.replace("C", "")) + 1;
            return List.of("C" + String.format("%03d", nextId));
        }
        return List.of("C001"); // Default if no records exist
    }


    @Override
    public Optional<Cashier> findNameById(String id) throws SQLException {
        return Optional.empty();
    }
}
