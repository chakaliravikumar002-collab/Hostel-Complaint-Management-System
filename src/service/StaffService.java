
package service;

import dao.StaffDAO;
import model.Staff;
import util.PasswordUtil;
import java.util.List;

public class StaffService {

    private StaffDAO staffDAO = new StaffDAO();

    // Name validation
    private boolean isValidName(String name) {

        return name != null
                && !name.isBlank()
                && name.length() <= 100;
    }

    // Email validation
    private boolean isValidEmail(String email) {

        if (email == null || email.isBlank()
                || email.length() > 100) {
            return false;
        }

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Phone number validation
    private boolean isValidPhone(String phone) {

        return phone != null
                && phone.matches("[6-9][0-9]{9}");
    }

    // Password validation
    private boolean isValidPassword(String password) {

        return password != null
                && !password.isBlank()
                && password.length() >= 8;
    }

    // Specialization validation
    private boolean isValidSpecialization(String specialization) {

        return specialization != null
                && !specialization.isBlank()
                && specialization.length() <= 50;
    }

    // Staff registration
    public boolean registerStaff(Staff staff, String password) {

        if (staff == null) {
            return false;
        }

        if (!isValidName(staff.getName())) {
            System.out.println("Invalid staff name.");
            return false;
        }

        if (!isValidEmail(staff.getEmail())) {
            System.out.println("Invalid email address.");
            return false;
        }

        if (!isValidPhone(staff.getPhone())) {
            System.out.println("Invalid phone number.");
            return false;
        }

        if (!isValidPassword(password)) {
            System.out.println("Invalid password.");
            return false;
        }

        if (!isValidSpecialization(staff.getSpecialization())) {
            System.out.println("Invalid specialization.");
            return false;
        }

        Staff existingStaff =
                staffDAO.getStaffByEmail(staff.getEmail());

        if (existingStaff != null) {
            System.out.println("Email already registered.");
            return false;
        }

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        staff.setPasswordHash(hashedPassword);

        return staffDAO.addStaff(staff);
    }

    // Staff login
    public Staff loginStaff(String email, String password) {

        if (!isValidEmail(email) || password == null) {
            return null;
        }

        Staff staff = staffDAO.getStaffByEmail(email);

        if (staff == null) {
            return null;
        }

        boolean validPassword =
                PasswordUtil.verifyPassword(
                        password,
                        staff.getPasswordHash());

        if (validPassword) {
            return staff;
        }

        return null;
    }

    // Retrieve staff by ID
    public Staff getStaffById(int staffId) {

        if (staffId <= 0) {
            return null;
        }

        return staffDAO.getStaffById(staffId);
    }

    // Retrieve all staff
    public List<Staff> getAllStaff() {

        return staffDAO.getAllStaff();
    }

    // Update staff details
    public boolean updateStaff(Staff staff) {

        if (staff == null || staff.getStaffId() <= 0) {
            return false;
        }

        if (!isValidName(staff.getName())
                || !isValidPhone(staff.getPhone())
                || !isValidSpecialization(
                        staff.getSpecialization())) {

            System.out.println("Invalid staff details.");
            return false;
        }

        Staff existingStaff =
                staffDAO.getStaffById(staff.getStaffId());

        if (existingStaff == null) {
            System.out.println("Staff not found.");
            return false;
        }

        return staffDAO.updateStaff(staff);
    }
}

