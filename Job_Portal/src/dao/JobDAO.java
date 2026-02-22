package dao;

import java.sql.*;
import java.util.*;
import model.*;

public class JobDAO {

    private Connection conn = DBConnection.getInstance().getConnection();

    // ================= POST JOB =================
    public void postJob(String title, String desc, String employerName,
                        String salary, String tags) throws SQLException {

        String sql = "INSERT INTO job_listings(title, description, employer_name, salary_range, tags) " +
                     "VALUES (?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, title);
        ps.setString(2, desc);
        ps.setString(3, employerName);
        ps.setString(4, salary);
        ps.setString(5, tags);

        ps.executeUpdate();
    }

    // ================= SEARCH JOBS =================
    public List<JobListing> searchJobs(String keyword) throws SQLException {

        List<JobListing> list = new ArrayList<>();

        String sql = "SELECT * FROM job_listings WHERE title LIKE ? OR tags LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            Employer emp = new Employer(
                0,
                rs.getString("employer_name"),
                "",
                "",
                rs.getString("employer_name"),
                ""
            );

            JobListing job = new JobListing(
                rs.getInt("job_id"),
                rs.getString("title"),
                rs.getString("description"),
                emp,
                rs.getString("salary_range"),
                rs.getString("tags")
            );

            list.add(job);
        }
        return list;
    }

    // ================= GET EMPLOYER EMAIL BY JOB TITLE =================
    public String getEmployerEmailByJobTitle(String jobTitle) throws SQLException {

        String sql =
            "SELECT u.email " +
            "FROM users u JOIN job_listings j " +
            "ON u.name = j.employer_name " +
            "WHERE j.title = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, jobTitle);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getString("email");
        }
        return null;
    }

    // ================= RECOMMENDED JOBS (NEW FEATURE) =================
    public List<JobListing> getRecommendedJobs(String skills) throws SQLException {

        List<JobListing> list = new ArrayList<>();

        // If skills are empty, return empty list
        if (skills == null || skills.trim().isEmpty()) {
            return list;
        }

        String sql = "SELECT * FROM job_listings WHERE tags LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + skills + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {

            Employer emp = new Employer(
                0,
                rs.getString("employer_name"),
                "",
                "",
                rs.getString("employer_name"),
                ""
            );

            JobListing job = new JobListing(
                rs.getInt("job_id"),
                rs.getString("title"),
                rs.getString("description"),
                emp,
                rs.getString("salary_range"),
                rs.getString("tags")
            );

            list.add(job);
        }

        return list;
    }
}
