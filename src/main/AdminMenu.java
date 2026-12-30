package main;

import java.util.Scanner;
import java.util.List;

import model.Admin;
import model.Staff;
import model.Complaint;

import service.AdminService;
import service.StaffService;
import service.ComplaintService;

import util.InputUtil;
import util.DatabaseException;
import util.ExceptionUtil;

public class AdminMenu {

    private final Scanner sc;

    private final AdminService adminService =
            new AdminService();

    private final StaffService staffService =
            new StaffService();

    private final ComplaintService complaintService =
            new ComplaintService();

    public AdminMenu(Scanner sc) {
        this.sc = sc;
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n------ ADMIN MENU ------");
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

        System.out.println("\n--- ADMIN LOGIN ---");

        String email =
                InputUtil.readString(sc, "Enter email: ");

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        Admin admin =
                adminService.loginAdmin(email, password);

        if (admin != null) {

            System.out.println("Login successful.");
            System.out.println("Welcome, " + admin.getName());

            showDashboard(admin);

        } else {

            System.out.println("Invalid email or password.");
        }
    }

    private void showDashboard(Admin admin) {

        while (true) {

            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. View Profile");
            System.out.println("2. Register Staff");
            System.out.println("3. View All Staff");
            System.out.println("4. View All Complaints");
            System.out.println("5. Search Complaint by ID");
            System.out.println("6. Assign Complaint to Staff");
            System.out.println("7. View Complaints by Status");
            System.out.println("8. Logout");

            int choice =
                    InputUtil.readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        viewProfile(admin);
                        break;

                    case 2:
                        registerStaff();
                        break;

                    case 3:
                        viewAllStaff();
                        break;

                    case 4:
                        viewAllComplaints();
                        break;

                    case 5:
                        searchComplaint();
                        break;

                    case 6:
                        assignComplaint(admin);
                        break;

                    case 7:
                        viewComplaintsByStatus();
                        break;

                    case 8:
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

    private void viewProfile(Admin admin) {

        System.out.println("\n--- ADMIN PROFILE ---");

        System.out.println("Admin ID: " +
                admin.getAdminId());

        System.out.println("Name: " +
                admin.getName());

        System.out.println("Email: " +
                admin.getEmail());
    }

    private void registerStaff() {

        System.out.println("\n--- STAFF REGISTRATION ---");

        Staff staff = new Staff();

        staff.setName(
                InputUtil.readString(sc, "Enter staff name: "));

        staff.setEmail(
                InputUtil.readString(sc, "Enter email: "));

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        staff.setPhone(
                InputUtil.readString(sc, "Enter phone number: "));

        staff.setSpecialization(
                InputUtil.readString(sc, "Enter specialization: "));

        boolean result =
                staffService.registerStaff(staff, password);

        if (result) {

            System.out.println("Staff registration successful.");

        } else {

            System.out.println("Staff registration failed.");
        }
    }

    private void viewAllStaff() {

        System.out.println("\n--- ALL STAFF ---");

        List<Staff> staffList =
                staffService.getAllStaff();

        if (staffList == null || staffList.isEmpty()) {

            System.out.println("No staff found.");
            return;
        }

        for (Staff staff : staffList) {

            System.out.println("---------------------------");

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
    }

    private void viewAllComplaints() {

        System.out.println("\n--- ALL COMPLAINTS ---");

        List<Complaint> complaints =
                complaintService.getAllComplaints();

        if (complaints == null || complaints.isEmpty()) {

            System.out.println("No complaints found.");
            return;
        }

        for (Complaint complaint : complaints) {

            displayComplaint(complaint);
        }
    }

    private void searchComplaint() {

        System.out.println("\n--- SEARCH COMPLAINT ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        if (complaint == null) {

            System.out.println("Complaint not found.");
            return;
        }

        displayComplaint(complaint);
    }

    private void assignComplaint(Admin admin) {

        System.out.println("\n--- ASSIGN COMPLAINT ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        if (complaint == null) {

            System.out.println("Complaint not found.");
            return;
        }

        if (!"PENDING".equals(complaint.getStatus())) {

            System.out.println(
                    "Only pending complaints can be assigned.");

            return;
        }

        viewAllStaff();

        int staffId =
                InputUtil.readInt(sc, "Enter staff ID: ");

        Staff staff =
                staffService.getStaffById(staffId);

        if (staff == null) {

            System.out.println("Staff not found.");
            return;
        }

        boolean result =
                complaintService.assignStaff(
                        complaintId,
                        staffId,
                        admin.getAdminId());

        if (result) {

            System.out.println("Complaint assigned successfully.");

        } else {

            System.out.println("Complaint assignment failed.");
        }
    }

    private void viewComplaintsByStatus() {

        System.out.println("\n--- FILTER COMPLAINTS ---");

        System.out.println("PENDING");
        System.out.println("ASSIGNED");
        System.out.println("IN_PROGRESS");
        System.out.println("RESOLVED");

        String status =
                InputUtil.readString(sc, "Enter status: ")
                        .toUpperCase();

        if (!status.equals("PENDING") &&
                !status.equals("ASSIGNED") &&
                !status.equals("IN_PROGRESS") &&
                !status.equals("RESOLVED")) {

            System.out.println("Invalid status.");
            return;
        }

        List<Complaint> complaints =
                complaintService.getAllComplaints();

        if (complaints == null || complaints.isEmpty()) {

            System.out.println("No complaints found.");
            return;
        }

        boolean found = false;

        for (Complaint complaint : complaints) {

            if (status.equals(complaint.getStatus())) {

                displayComplaint(complaint);
                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No complaints found with this status.");
        }
    }

    private void displayComplaint(Complaint complaint) {

        System.out.println("---------------------------");

        System.out.println("Complaint ID: " +
                complaint.getComplaintId());

        System.out.println("Student ID: " +
                complaint.getStudentId());

        System.out.println("Staff ID: " +
                complaint.getStaffId());

        System.out.println("Assigned By: " +
                complaint.getAssignedBy());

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