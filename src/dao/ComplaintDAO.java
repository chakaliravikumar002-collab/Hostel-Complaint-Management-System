package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import model.Complaint;

import util.DBConnection;
import util.DatabaseException;

public class ComplaintDAO {

    public boolean addComplaint(Complaint complaint) {

        String sql = "INSERT INTO complaints "
                + "(student_id, category, title, description) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaint.getStudentId());
            ps.setString(2, complaint.getCategory());
            ps.setString(3, complaint.getTitle());
            ps.setString(4, complaint.getDescription());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to register complaint.", e);
        }
    }

    private Complaint mapComplaint(ResultSet rs)
            throws SQLException {

        Complaint complaint = new Complaint();

        complaint.setComplaintId(rs.getInt("complaint_id"));
        complaint.setStudentId(rs.getInt("student_id"));

        complaint.setStaffId(
                rs.getObject("staff_id", Integer.class));

        complaint.setAssignedBy(
                rs.getObject("assigned_by", Integer.class));

        complaint.setCategory(rs.getString("category"));
        complaint.setTitle(rs.getString("title"));
        complaint.setDescription(rs.getString("description"));
        complaint.setStatus(rs.getString("status"));

        complaint.setResolutionRemarks(
                rs.getString("resolution_remarks"));

        complaint.setCreatedAt(rs.getTimestamp("created_at"));
        complaint.setUpdatedAt(rs.getTimestamp("updated_at"));
        complaint.setResolvedAt(rs.getTimestamp("resolved_at"));

        return complaint;
    }

    public Complaint getComplaintById(int complaintId) {

        String sql =
                "SELECT * FROM complaints WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return mapComplaint(rs);
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve complaint by ID.", e);
        }

        return null;
    }

    public List<Complaint> getAllComplaints() {

        List<Complaint> complaintList = new ArrayList<>();

        String sql = "SELECT * FROM complaints";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Complaint complaint = mapComplaint(rs);

                complaintList.add(complaint);
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve all complaints.", e);
        }

        return complaintList;
    }

    public List<Complaint> getComplaintsByStudentId(int studentId) {

        List<Complaint> complaintList = new ArrayList<>();

        String sql =
                "SELECT * FROM complaints WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Complaint complaint = mapComplaint(rs);

                    complaintList.add(complaint);
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve student complaints.", e);
        }

        return complaintList;
    }

    public List<Complaint> getComplaintsByStaffId(int staffId) {

        List<Complaint> complaintList = new ArrayList<>();

        String sql =
                "SELECT * FROM complaints WHERE staff_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, staffId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Complaint complaint = mapComplaint(rs);

                    complaintList.add(complaint);
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve assigned complaints.", e);
        }

        return complaintList;
    }

    public boolean assignStaff(int complaintId,
                               int staffId,
                               int adminId) {

        String sql = "UPDATE complaints "
                + "SET staff_id = ?, assigned_by = ?, "
                + "status = 'ASSIGNED', "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE complaint_id = ? "
                + "AND status = 'PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, staffId);
            ps.setInt(2, adminId);
            ps.setInt(3, complaintId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to assign complaint to staff.", e);
        }
    }

    public boolean updateComplaintStatus(int complaintId,
                                         int staffId,
                                         String status,
                                         String remarks) {

        String previousStatus;

        if ("IN_PROGRESS".equals(status)) {

            previousStatus = "ASSIGNED";

        } else if ("RESOLVED".equals(status)) {

            previousStatus = "IN_PROGRESS";

            if (remarks == null || remarks.isBlank()) {

                return false;
            }

        } else {

            return false;
        }

        String sql = "UPDATE complaints "
                + "SET status = ?, resolution_remarks = ?, "
                + "resolved_at = CASE "
                + "WHEN ? = 'RESOLVED' THEN CURRENT_TIMESTAMP "
                + "ELSE NULL END, "
                + "updated_at = CURRENT_TIMESTAMP "
                + "WHERE complaint_id = ? "
                + "AND staff_id = ? AND status = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, remarks);
            ps.setString(3, status);
            ps.setInt(4, complaintId);
            ps.setInt(5, staffId);
            ps.setString(6, previousStatus);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to update complaint status.", e);
        }
    }
}