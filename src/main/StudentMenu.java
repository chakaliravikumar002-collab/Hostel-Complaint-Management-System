package main;

import java.util.Scanner;

import model.Student;
import model.Complaint;
import model.Feedback;

import service.StudentService;
import service.ComplaintService;
import service.FeedbackService;

import util.InputUtil;
import util.DatabaseException;
import util.ExceptionUtil;

public class StudentMenu {

    private final Scanner sc;

    private final StudentService studentService =
            new StudentService();

    private final ComplaintService complaintService =
            new ComplaintService();

    private final FeedbackService feedbackService =
            new FeedbackService();

    public StudentMenu(Scanner sc) {
        this.sc = sc;
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n------ STUDENT MENU ------");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back to Main Menu");

            int choice = InputUtil.readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        register();
                        break;

                    case 2:
                        login();
                        break;

                    case 3:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (DatabaseException e) {

                ExceptionUtil.handleDatabaseException(e);
            }
        }
    }

    private void register() {

        System.out.println("\n--- STUDENT REGISTRATION ---");

        Student student = new Student();

        student.setName(
                InputUtil.readString(sc, "Enter name: "));

        student.setEmail(
                InputUtil.readString(sc, "Enter email: "));

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        student.setPhone(
                InputUtil.readString(sc, "Enter phone number: "));

        student.setRoomNumber(
                InputUtil.readString(sc, "Enter room number: "));

        boolean result =
                studentService.registerStudent(student, password);

        if (result) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Registration failed.");
        }
    }

    private void login() {

        System.out.println("\n--- STUDENT LOGIN ---");

        String email =
                InputUtil.readString(sc, "Enter email: ");

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        Student student =
                studentService.loginStudent(email, password);

        if (student != null) {

            System.out.println("Login successful.");
            System.out.println("Welcome, " + student.getName());

            showDashboard(student);

        } else {
            System.out.println("Invalid email or password.");
        }
    }

    private void showDashboard(Student student) {

        while (true) {

            System.out.println("\n--- STUDENT DASHBOARD ---");
            System.out.println("1. View Profile");
            System.out.println("2. Submit Complaint");
            System.out.println("3. View My Complaints");
            System.out.println("4. Track Complaint Status");
            System.out.println("5. Submit Feedback");
            System.out.println("6. View My Feedback");
            System.out.println("7. Logout");

            int choice = InputUtil.readInt(sc, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        viewProfile(student);
                        break;

                    case 2:
                        submitComplaint(student);
                        break;

                    case 3:
                        viewComplaints(student);
                        break;

                    case 4:
                        trackComplaint(student);
                        break;

                    case 5:
                        submitFeedback(student);
                        break;

                    case 6:
                        viewFeedback(student);
                        break;

                    case 7:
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

    private void viewProfile(Student student) {

        System.out.println("\n--- MY PROFILE ---");

        System.out.println("Student ID: " +
                student.getStudentId());

        System.out.println("Name: " +
                student.getName());

        System.out.println("Email: " +
                student.getEmail());

        System.out.println("Phone: " +
                student.getPhone());

        System.out.println("Room Number: " +
                student.getRoomNumber());
    }

    private void submitComplaint(Student student) {

        System.out.println("\n--- SUBMIT COMPLAINT ---");

        Complaint complaint = new Complaint();

        complaint.setStudentId(student.getStudentId());

        System.out.println("Available Categories:");
        System.out.println("ELECTRICAL");
        System.out.println("PLUBING");
        System.out.println("INTERNET");
        System.out.println("FURNITURE");
        System.out.println("CLEANLINESS");
        System.out.println("FOOD");
        System.out.println("OTHER");

        complaint.setCategory(
                InputUtil.readString(sc, "Enter category: ")
                        .toUpperCase());

        complaint.setTitle(
                InputUtil.readString(sc, "Enter complaint title: "));

        complaint.setDescription(
                InputUtil.readString(sc, "Enter description: "));

        boolean result =
                complaintService.registerComplaint(complaint);

        if (result) {
            System.out.println("Complaint submitted successfully.");
        } else {
            System.out.println("Complaint submission failed.");
        }
    }

    private void viewComplaints(Student student) {

        System.out.println("\n--- MY COMPLAINTS ---");

        var complaints =
                complaintService.getComplaintsByStudentId(
                        student.getStudentId());

        if (complaints == null || complaints.isEmpty()) {

            System.out.println("No complaints found.");
            return;
        }

        for (Complaint complaint : complaints) {

            System.out.println("---------------------------");

            System.out.println("Complaint ID: " +
                    complaint.getComplaintId());

            System.out.println("Category: " +
                    complaint.getCategory());

            System.out.println("Title: " +
                    complaint.getTitle());

            System.out.println("Description: " +
                    complaint.getDescription());

            System.out.println("Status: " +
                    complaint.getStatus());
        }
    }

    private void trackComplaint(Student student) {

        System.out.println("\n--- TRACK COMPLAINT ---");

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        if (complaint == null ||
                complaint.getStudentId() != student.getStudentId()) {

            System.out.println("Complaint not found.");
            return;
        }

        System.out.println("Complaint ID: " +
                complaint.getComplaintId());

        System.out.println("Title: " +
                complaint.getTitle());

        System.out.println("Status: " +
                complaint.getStatus());

        System.out.println("Assigned Staff ID: " +
                complaint.getStaffId());

        System.out.println("Resolution Remarks: " +
                complaint.getResolutionRemarks());
    }

    private void submitFeedback(Student student) {

        System.out.println("\n--- SUBMIT FEEDBACK ---");

        Feedback feedback = new Feedback();

        int complaintId =
                InputUtil.readInt(sc, "Enter complaint ID: ");

        feedback.setComplaintId(complaintId);

        int rating =
                InputUtil.readInt(sc, "Enter rating (1-5): ");

        feedback.setRating(rating);

        feedback.setComments(
                InputUtil.readString(sc, "Enter comments: "));

        boolean result =
                feedbackService.submitFeedback(
                        feedback, student.getStudentId());

        if (result) {
            System.out.println("Feedback submitted successfully.");
        } else {
            System.out.println("Feedback submission failed.");
        }
    }

    private void viewFeedback(Student student) {

        System.out.println("\n--- MY FEEDBACK ---");

        var feedbackList =
                feedbackService.getFeedbackByStudentId(
                        student.getStudentId());

        if (feedbackList == null || feedbackList.isEmpty()) {

            System.out.println("No feedback found.");
            return;
        }

        for (Feedback feedback : feedbackList) {

            System.out.println("---------------------------");

            System.out.println("Feedback ID: " +
                    feedback.getFeedbackId());

            System.out.println("Complaint ID: " +
                    feedback.getComplaintId());

            System.out.println("Rating: " +
                    feedback.getRating());

            System.out.println("Comments: " +
                    feedback.getComments());
        }
    }
}