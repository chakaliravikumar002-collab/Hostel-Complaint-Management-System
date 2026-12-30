package main;

import java.util.Scanner;
import java.util.List;
import java.util.Objects;

import model.Staff;
import model.Complaint;

import service.StaffService;
import service.ComplaintService;

import util.InputUtil;
import util.DatabaseException;
import util.ExceptionUtil;

public class StaffMenu {

    private final Scanner sc;

    private final StaffService staffService =
            new StaffService();

    private final ComplaintService complaintService =
            new ComplaintService();

    public StaffMenu(Scanner sc) {
        this.sc = sc;
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n------ STAFF MENU ------");
            System.out.println("1. Login");
            System.out.println("2. Back to Main Menu");

            int choice =
                    InputUtil.readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        login();
                        break;

                    case 2:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (DatabaseException e) {

                ExceptionUtil.handleDatabaseException(e);
            }
        }
    }

    private void login() {

        System.out.println("\n--- STAFF LOGIN ---");

        String email =
                InputUtil.readString(sc, "Enter email: ");

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        Staff staff =
                staffService.loginStaff(email, password);

        if (staff != null) {

            System.out.println("Login successful.");
            System.out.println("Welcome, " + staff.getName());

            showDashboard(staff);

        } else {

            System.out.println("Invalid email or password.");
        }
    }

    private void showDashboard(Staff staff) {

        while (true) {

            System.out.println("\n--- STAFF DASHBOARD ---");
            System.out.println("1. View Profile");
            System.out.println("2. View Assigned Complaints");
            System.out.println("3. View Complaint Details");
            System.out.println("4. Start Maintenance Work");
            System.out.println("5. Resolve Complaint");
            System.out.println("6. Logout");

            int choice =
                    InputUtil.readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        viewProfile(staff);
                        break;

                    case 2:
                        viewAssignedComplaints(staff);
                        break;

                    case 3:
                        viewComplaintDetails(staff);
                        break;

                    case 4:
                        startMaintenance(staff);
                        break;

                    case 5:
                        resolveComplaint(staff);
                        break;

                    case 6:
                        System.out.println("Logout successful.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (DatabaseException e) {

                ExceptionUtil.handleDatabaseException(e);
            }
        }
    }

    private void viewProfile(Staff staff) {

        System.out.println("\n--- STAFF PROFILE ---");

        System.out.println("Staff ID: " +
                staff.getStaffId());

        System.out.println("Name: " +
                staff.getName());

        System.out.println("Email: " +
                staff.getEmail());

        System.out.println("Phone: " +
                staff.getPhone());

        System.out.println("Specialization: " +
                staff.getSpecialization());
    }

    private void viewAssignedComplaints(Staff staff) {

        System.out.println("\n--- MY ASSIGNED COMPLAINTS ---");

        List<Complaint> complaints =
                complaintService.getComplaintsByStaffId(
                        staff.getStaffId());

        if (complaints == null || complaints.isEmpty()) {

            System.out.println("No assigned complaints found.");
            return;
        }

        for (Complaint complaint : complaints) {

            displayComplaint(complaint);
        }
    }

    private void viewComplaintDetails(Staff staff) {

        System.out.println("\n--- COMPLAINT DETAILS ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                getOwnComplaint(complaintId, staff);

        if (complaint == null) {
            return;
        }

        displayComplaint(complaint);
    }

    private void startMaintenance(Staff staff) {

        System.out.println("\n--- START MAINTENANCE WORK ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                getOwnComplaint(complaintId, staff);

        if (complaint == null) {
            return;
        }

        if (!"ASSIGNED".equals(complaint.getStatus())) {

            System.out.println(
                    "Only assigned complaints can be started.");

            return;
        }

        boolean result =
                complaintService.updateComplaintStatus(
                        complaintId,
                        staff.getStaffId(),
                        "IN_PROGRESS",
                        null);

        if (result) {

            System.out.println("Maintenance work started.");
            System.out.println("Status updated to IN_PROGRESS.");

        } else {

            System.out.println("Status update failed.");
        }
    }

    private void resolveComplaint(Staff staff) {

        System.out.println("\n--- RESOLVE COMPLAINT ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                getOwnComplaint(complaintId, staff);

        if (complaint == null) {
            return;
        }

        if (!"IN_PROGRESS".equals(complaint.getStatus())) {

            System.out.println(
                    "Only in-progress complaints can be resolved.");

            return;
        }

        String remarks =
                InputUtil.readString(sc, "Enter resolution remarks: ");

        if (remarks.isEmpty()) {

            System.out.println("Resolution remarks are required.");
            return;
        }

        boolean result =
                complaintService.updateComplaintStatus(
                        complaintId,
                        staff.getStaffId(),
                        "RESOLVED",
                        remarks);

        if (result) {

            System.out.println("Complaint resolved successfully.");
            System.out.println("Status updated to RESOLVED.");

        } else {

            System.out.println("Complaint resolution failed.");
        }
    }

    private Complaint getOwnComplaint(
            int complaintId, Staff staff) {

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        if (complaint == null ||
                !Objects.equals(
                        complaint.getStaffId(),
                        staff.getStaffId())) {

            System.out.println(
                    "Complaint not found or not assigned to you.");

            return null;
        }

        return complaint;
    }

    private void displayComplaint(Complaint complaint) {

        System.out.println("---------------------------");

        System.out.println("Complaint ID: " +
                complaint.getComplaintId());

        System.out.println("Student ID: " +
                complaint.getStudentId());

        System.out.println("Category: " +
                complaint.getCategory());

        System.out.println("Title: " +
                complaint.getTitle());

        System.out.println("Description: " +
                complaint.getDescription());

        System.out.println("Status: " +
                complaint.getStatus());

        System.out.println("Resolution Remarks: " +
                complaint.getResolutionRemarks());
    }
}