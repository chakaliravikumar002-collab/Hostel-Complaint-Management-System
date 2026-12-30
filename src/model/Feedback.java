package model;

import java.sql.Timestamp;

public class Feedback {

	 private int feedbackId;
	    private int complaintId;
	    private int rating;
	    private String comments;
	    private Timestamp createdAt;

	    public Feedback() {
	    }

	    public Feedback(int feedbackId, int complaintId,
	                    int rating, String comments,
	                    Timestamp createdAt) {

	        this.feedbackId = feedbackId;
	        this.complaintId = complaintId;
	        this.rating = rating;
	        this.comments = comments;
	        this.createdAt = createdAt;
	    }

	    public int getFeedbackId() {
	        return feedbackId;
	    }

	    public void setFeedbackId(int feedbackId) {
	        this.feedbackId = feedbackId;
	    }

	    public int getComplaintId() {
	        return complaintId;
	    }

	    public void setComplaintId(int complaintId) {
	        this.complaintId = complaintId;
	    }

	    public int getRating() {
	        return rating;
	    }

	    public void setRating(int rating) {
	        this.rating = rating;
	    }

	    public String getComments() {
	        return comments;
	    }

	    public void setComments(String comments) {
	        this.comments = comments;
	    }

	    public Timestamp getCreatedAt() {
	        return createdAt;
	    }

	    public void setCreatedAt(Timestamp createdAt) {
	        this.createdAt = createdAt;
	    }
}
