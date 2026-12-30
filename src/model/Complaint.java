package model;

import java.sql.Timestamp;

public class Complaint {

	 private int complaintId;
	    private int studentId;
	    private Integer staffId;
	    private Integer assignedBy;
	    private String category;
	    private String title;
	    private String description;
	    private String status = "PENDING";
	    private String resolutionRemarks;
	    private Timestamp createdAt;
	    private Timestamp updatedAt;
	    private Timestamp resolvedAt;

	    public Complaint() {
	    }

	    public Complaint(int complaintId, int studentId,
	                     Integer staffId, Integer assignedBy,
	                     String category, String title,
	                     String description, String status,
	                     String resolutionRemarks,
	                     Timestamp createdAt,
	                     Timestamp updatedAt,
	                     Timestamp resolvedAt) {

	        this.complaintId = complaintId;
	        this.studentId = studentId;
	        this.staffId = staffId;
	        this.assignedBy = assignedBy;
	        this.category = category;
	        this.title = title;
	        this.description = description;
	        this.status = status;
	        this.resolutionRemarks = resolutionRemarks;
	        this.createdAt = createdAt;
	        this.updatedAt = updatedAt;
	        this.resolvedAt = resolvedAt;
	    }

	    public int getComplaintId() {
	        return complaintId;
	    }

	    public void setComplaintId(int complaintId) {
	        this.complaintId = complaintId;
	    }

	    public int getStudentId() {
	        return studentId;
	    }

	    public void setStudentId(int studentId) {
	        this.studentId = studentId;
	    }

	    public Integer getStaffId() {
	        return staffId;
	    }

	    public void setStaffId(Integer staffId) {
	        this.staffId = staffId;
	    }

	    public Integer getAssignedBy() {
	        return assignedBy;
	    }

	    public void setAssignedBy(Integer assignedBy) {
	        this.assignedBy = assignedBy;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public void setTitle(String title) {
	        this.title = title;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public String getResolutionRemarks() {
	        return resolutionRemarks;
	    }

	    public void setResolutionRemarks(String resolutionRemarks) {
	        this.resolutionRemarks = resolutionRemarks;
	    }

	    public Timestamp getCreatedAt() {
	        return createdAt;
	    }

	    public void setCreatedAt(Timestamp createdAt) {
	        this.createdAt = createdAt;
	    }

	    public Timestamp getUpdatedAt() {
	        return updatedAt;
	    }

	    public void setUpdatedAt(Timestamp updatedAt) {
	        this.updatedAt = updatedAt;
	    }

	    public Timestamp getResolvedAt() {
	        return resolvedAt;
	    }

	    public void setResolvedAt(Timestamp resolvedAt) {
	        this.resolvedAt = resolvedAt;
	    }
}
