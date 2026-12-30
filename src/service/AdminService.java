
package service;

import dao.AdminDAO;
import model.Admin;
import util.PasswordUtil;

public class AdminService {

    private AdminDAO adminDAO = new AdminDAO();

    // Email validation
    private boolean isValidEmail(String email) {

        if (email == null || email.isBlank()
                || email.length() > 100) {
            return false;
        }

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Admin login
    public Admin loginAdmin(String email, String password) {

        if (!isValidEmail(email)
                || password == null
                || password.isBlank()) {
            return null;
        }

        Admin admin = adminDAO.getAdminByEmail(email);

        if (admin == null) {
            return null;
        }

        boolean validPassword =
                PasswordUtil.verifyPassword(
                        password,
                        admin.getPasswordHash());

        if (validPassword) {
            return admin;
        }

        return null;
    }
}

