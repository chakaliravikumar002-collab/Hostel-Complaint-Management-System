
package service;

import dao.ComplaintDAO;
import dao.StudentDAO;
import dao.StaffDAO;
import model.Complaint;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

public class ComplaintService {

    private ComplaintDAO complaintDAO = new ComplaintDAO();
    private StudentDAO studentDAO = new StudentDAO();
    private StaffDAO staffDAO = new StaffDAO();

    private static final Set<String> VALID_CATEGORIES = Set.of(
            "ELECTRICAL",
            "PLUBING",
            "INTERNET",
            "FURNITURE",
            "CLEANLINESS",
            "FOOD",
            "OTHER"
    );

    // Category validation
    private boolean isValidCategory(String category) {

        return category != null
                && VALID_CATEGORIES.contains(category);
    }

    // Title validation
    private boolean isValidTitle(String title) {

        return title != null
                && !title.isBlank()
                && title.length() <= 100;
    }

    // Description validation
    private boolean isValidDescription(String description) {

        return description != null
                && !description.isBlank();
    }

    // Register complaint
    public boolean registerComplaint(Complaint complaint) {

        if (complaint == null) {
            return false;
        }

        if (complaint.getStudentId() <= 0
                || studentDAO.getStudentById(
                        complaint.getStudentId()) == null) {

            System.out.println("Invalid student.");
            return false;
        }

        if (!isValidCategory(complaint.getCategory())) {
            System.out.println("Invalid complaint category.");
            return false;
        }

        if (!isValidTitle(complaint.getTitle())) {
            System.out.println("Invalid complaint title.");
            return false;
        }

        if (!isValidDescription(complaint.getDescription())) {
            System.out.println("Invalid complaint description.");
            return false;
        }

        complaint.setStatus("PENDING");
        complaint.setStaffId(null);
        complaint.setAssignedBy(null);
        complaint.setResolutionRemarks(null);
        complaint.setResolvedAt(null);

        return complaintDAO.addComplaint(complaint);
    }

    // Retrieve complaint by ID
    public Complaint getComplaintById(int complaintId) {

        if (complaintId <= 0) {
            return null;
        }

        return complaintDAO.getComplaintById(complaintId);
    }

    // Retrieve all complaints
    public List<Complaint> getAllComplaints() {

        return complaintDAO.getAllComplaints();
    }

    // Retrieve complaints by student ID
    public List<Complaint> getComplaintsByStudentId(int studentId) {

        if (studentId <= 0) {
            return new ArrayList<>();
        }

        return complaintDAO.getComplaintsByStudentId(studentId);
    }

    // Retrieve complaints by staff ID
    public List<Complaint> getComplaintsByStaffId(int staffId) {

        if (staffId <= 0) {
            return new ArrayList<>();
        }

        return complaintDAO.getComplaintsByStaffId(staffId);
    }

    // Assign staff to complaint
    public boolean assignStaff(int complaintId,
                               int staffId,
                               int adminId) {

        if (complaintId <= 0 || staffId <= 0 || adminId <= 0) {
            System.out.println("Invalid ID.");
            return false;
        }

        Complaint complaint =
                complaintDAO.getComplaintById(complaintId);

        if (complaint == null) {
            System.out.println("Complaint not found.");
            return false;
        }

        if (!"PENDING".equals(complaint.getStatus())) {
            System.out.println("Only pending complaints can be assigned.");
            return false;
        }

        if (staffDAO.getStaffById(staffId) == null) {
            System.out.println("Staff member not found.");
            return false;
        }

        return complaintDAO.assignStaff(
                complaintId, staffId, adminId);
    }

    // Update complaint status
    public boolean updateComplaintStatus(int complaintId,
                                         int staffId,
                                         String status,
                                         String remarks) {

        if (complaintId <= 0 || staffId <= 0 || status == null) {
            System.out.println("Invalid complaint details.");
            return false;
        }

        Complaint complaint =
                complaintDAO.getComplaintById(complaintId);

        if (complaint == null) {
            System.out.println("Complaint not found.");
            return false;
        }

        if (complaint.getStaffId() == null
                || complaint.getStaffId() != staffId) {

            System.out.println("Complaint is not assigned to this staff.");
            return false;
        }

        String currentStatus = complaint.getStatus();

        boolean validTransition =
                ("ASSIGNED".equals(currentStatus)
                        && "IN_PROGRESS".equals(status))
                ||
                ("IN_PROGRESS".equals(currentStatus)
                        && "RESOLVED".equals(status));

        if (!validTransition) {
            System.out.println("Invalid status transition.");
            return false;
        }

        if ("RESOLVED".equals(status)
                && (remarks == null || remarks.isBlank())) {

            System.out.println("Resolution remarks are required.");
            return false;
        }

        return complaintDAO.updateComplaintStatus(
                complaintId, staffId, status, remarks);
    }
}

