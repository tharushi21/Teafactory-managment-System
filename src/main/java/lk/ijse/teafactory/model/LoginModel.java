//package lk.ijse.teafactory.model;
//
//import lk.ijse.teafactory. db.DBConnection;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//
//public class LoginModel {
//
//    public String logIn(String username, String password) {
//        try {
//            Connection conn = DBConnection.getInstance().getConnection();
//            PreparedStatement stmt = conn.prepareStatement("SELECT user_role FROM Users WHERE user_id=? AND user_password=?");
//            stmt.setString(1, username);
//            stmt.setString(2, password);
//            ResultSet rs = stmt.executeQuery();
//
//            if (rs.next()) {
//                return rs.getString("user_role");
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//}
