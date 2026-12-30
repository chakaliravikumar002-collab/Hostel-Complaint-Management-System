
package service;

import dao.FeedbackDAO;
import dao.ComplaintDAO;
import model.Feedback;
import model.Complaint;
import java.util.List;
import java.util.ArrayList;

public class FeedbackService {

    private FeedbackDAO feedbackDAO = new FeedbackDAO();
    private ComplaintDAO complaintDAO = new ComplaintDAO();

    // Rating validation
    private boolean isValidRating(int rating) {

        return rating >= 1 && rating <= 5;
    }

    // Submit feedback
    public boolean submitFeedback(Feedback feedback,
                                  int studentId) {

        if (feedback == null || studentId <= 0) {
            return false;
        }

        if (feedback.getComplaintId() <= 0) {
            System.out.println("Invalid complaint ID.");
            return false;
        }

        if (!isValidRating(feedback.getRating())) {
            System.out.println("Rating must be between 1 and 5.");
            return false;
        }

        Complaint complaint = complaintDAO.getComplaintById(
                feedback.getComplaintId());

        if (complaint == null) {
            System.out.println("Complaint not found.");
            return false;
        }

        if (complaint.getStudentId() != studentId) {
            System.out.println("Complaint does not belong to this student.");
            return false;
        }

        if (!"RESOLVED".equals(complaint.getStatus())) {
            System.out.println("Feedback is allowed only for resolved complaints.");
            return false;
        }

        Feedback existingFeedback =
                feedbackDAO.getFeedbackByComplaintId(
                        feedback.getComplaintId());

        if (existingFeedback != null) {
            System.out.println("Feedback already submitted.");
            return false;
        }

        return feedbackDAO.addFeedback(feedback, studentId);
    }

    // Retrieve feedback by complaint ID
    public Feedback getFeedbackByComplaintId(int complaintId) {

        if (complaintId <= 0) {
            return null;
        }

        return feedbackDAO.getFeedbackByComplaintId(complaintId);
    }

    // Retrieve all feedback
    public List<Feedback> getAllFeedback() {

        return feedbackDAO.getAllFeedback();
    }

    // Retrieve feedback by student ID
    public List<Feedback> getFeedbackByStudentId(int studentId) {

        if (studentId <= 0) {
            return new ArrayList<>();
        }

        return feedbackDAO.getFeedbackByStudentId(studentId);
    }
}

