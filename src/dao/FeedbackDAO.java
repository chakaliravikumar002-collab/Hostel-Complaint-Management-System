package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import model.Feedback;

import util.DBConnection;
import util.DatabaseException;

public class FeedbackDAO {

    public boolean addFeedback(Feedback feedback, int studentId) {

        if (feedback.getRating() < 1 || feedback.getRating() > 5) {

            return false;
        }

        String sql = "INSERT INTO feedback "
                + "(complaint_id, rating, comments) "
                + "SELECT complaint_id, ?, ? "
                + "FROM complaints "
                + "WHERE complaint_id = ? "
                + "AND student_id = ? "
                + "AND status = 'RESOLVED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, feedback.getRating());
            ps.setString(2, feedback.getComments());
            ps.setInt(3, feedback.getComplaintId());
            ps.setInt(4, studentId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to submit feedback.", e);
        }
    }

    private Feedback mapFeedback(ResultSet rs)
            throws SQLException {

        Feedback feedback = new Feedback();

        feedback.setFeedbackId(rs.getInt("feedback_id"));
        feedback.setComplaintId(rs.getInt("complaint_id"));
        feedback.setRating(rs.getInt("rating"));
        feedback.setComments(rs.getString("comments"));
        feedback.setCreatedAt(rs.getTimestamp("created_at"));

        return feedback;
    }

    public Feedback getFeedbackByComplaintId(int complaintId) {

        String sql =
                "SELECT * FROM feedback WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return mapFeedback(rs);
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve feedback by complaint ID.", e);
        }

        return null;
    }

    public List<Feedback> getAllFeedback() {

        List<Feedback> feedbackList = new ArrayList<>();

        String sql = "SELECT * FROM feedback";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Feedback feedback = mapFeedback(rs);

                feedbackList.add(feedback);
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve all feedback.", e);
        }

        return feedbackList;
    }

    public List<Feedback> getFeedbackByStudentId(int studentId) {

        List<Feedback> feedbackList = new ArrayList<>();

        String sql = "SELECT f.* FROM feedback f "
                + "INNER JOIN complaints c "
                + "ON f.complaint_id = c.complaint_id "
                + "WHERE c.student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Feedback feedback = mapFeedback(rs);

                    feedbackList.add(feedback);
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve student feedback.", e);
        }

        return feedbackList;
    }
}