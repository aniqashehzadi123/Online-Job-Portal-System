package dao;

import java.sql.*;
import model.*;

public class UserDAO {

    private Connection conn = DBConnection.getInstance().getConnection();

    public boolean emailExists(String email) throws SQLException {
        PreparedStatement ps =
            conn.prepareStatement("SELECT user_id FROM users WHERE email=?");
        ps.setString(1, email);
        return ps.executeQuery().next();
    }

    public void saveUser(User user, String role) throws SQLException {
        PreparedStatement ps =
            conn.prepareStatement(
                "INSERT INTO users(name,email,password,role) VALUES (?,?,?,?)");
        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, role);
        ps.executeUpdate();
    }

    public User login(String email, String password) throws SQLException {
        PreparedStatement ps =
            conn.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?");
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            String role = rs.getString("role");
            String name = rs.getString("name");

            if (role.equals("JOBSEEKER")) {
                return new JobSeeker(0, name, email, password, "", "", "");
            } else {
                return new Employer(0, name, email, password, "Company", "");
            }
        }
        return null;
    }

    // ✅ DELETE ACCOUNT (NEW)
    public boolean deleteUser(String email, String password) throws SQLException {
        PreparedStatement ps =
            conn.prepareStatement(
                "DELETE FROM users WHERE email=? AND password=?");
        ps.setString(1, email);
        ps.setString(2, password);
        return ps.executeUpdate() > 0;
    }
}
