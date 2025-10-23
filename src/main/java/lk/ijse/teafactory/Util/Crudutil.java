package lk.ijse.teafactory.Util;

import lk.ijse.teafactory.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Crudutil {

    public static ResultSet executeQuery(String sql, Object... params) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pst = connection.prepareStatement(sql);

        for (int i = 0; i < params.length; i++) {
            pst.setObject(i + 1, params[i]);
        }

        return pst.executeQuery();
    }

    public static boolean executeUpdate(String sql, Object... params) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        for (int i = 0; i < params.length; i++) {
            pstm.setObject(i + 1, params[i]);
        }

        return pstm.executeUpdate() > 0;
    }
}
