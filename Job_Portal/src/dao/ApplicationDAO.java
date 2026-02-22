package dao;

import java.sql.*;
import java.util.*;

public class ApplicationDAO {

    private Connection conn = DBConnection.getInstance().getConnection();

    // ================= APPLY FOR JOB =================
    public void applyForJob(int jobId, String jobTitle,
                            String seekerEmail, String seekerName) throws SQLException {

        String sql =
            "INSERT INTO applications (job_id, job_title, seeker_email, seeker_name, status) " +
            "VALUES (?,?,?,?, 'PENDING')";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, jobId);
        ps.setString(2, jobTitle);
        ps.setString(3, seekerEmail);
        ps.setString(4, seekerName);
        ps.executeUpdate();
    }

    // ================= VIEW ALL APPLICATIONS =================
    public List<Map<String, String>> getAllApplications() throws SQLException {

        List<Map<String, String>> list = new ArrayList<>();

        String sql = "SELECT * FROM applications";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Map<String, String> row = new HashMap<>();
            row.put("id", rs.getString("application_id"));
            row.put("job", rs.getString("job_title"));
            row.put("seeker", rs.getString("seeker_name"));
            row.put("email", rs.getString("seeker_email"));
            row.put("status", rs.getString("status"));
            list.add(row);
        }
        return list;
    }

    // ================= UPDATE STATUS =================
    public boolean updateStatus(int applicationId, String status) throws SQLException {

        String sql =
            "UPDATE applications SET status=? WHERE application_id=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, applicationId);

        return ps.executeUpdate() > 0;
    }

    // ================= GET SEEKER EMAIL =================
    public String getSeekerEmailByApplicationId(int applicationId) throws SQLException {

        String sql =
            "SELECT seeker_email FROM applications WHERE application_id=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, applicationId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getString("seeker_email");
        }
        return null;
    }

    // ================= GET EMPLOYER NAME (NEW) =================
    public String getEmployerNameByApplicationId(int applicationId) throws SQLException {

        String sql =
            "SELECT j.employer_name " +
            "FROM applications a " +
            "JOIN job_listings j ON a.job_id = j.job_id " +
            "WHERE a.application_id = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, applicationId);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getString("employer_name");
        }
        return null;
    }
}
