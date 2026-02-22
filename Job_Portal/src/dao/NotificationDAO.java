package dao;

import java.sql.*;
import java.util.*;

public class NotificationDAO {

    private Connection conn = DBConnection.getInstance().getConnection();

    // ✅ SAVE NOTIFICATION
    public void addNotification(String userEmail, String message) throws SQLException {

        String sql = "INSERT INTO notifications(user_email, message) VALUES (?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, userEmail);
        ps.setString(2, message);

        ps.executeUpdate();
    }

    // ✅ VIEW NOTIFICATIONS
    public List<String> getNotifications(String userEmail) throws SQLException {

        List<String> list = new ArrayList<>();

        String sql = "SELECT message FROM notifications WHERE user_email=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, userEmail);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(rs.getString("message"));
        }
        return list;
    }
}
