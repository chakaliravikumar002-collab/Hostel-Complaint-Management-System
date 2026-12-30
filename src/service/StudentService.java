
package service;

import dao.StudentDAO;
import model.Student;
import util.PasswordUtil;
import java.util.List;

public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();

    // Name validation
    private boolean isValidName(String name) {

        if (name == null || name.isBlank()) {
            return false;
        }

        return name.length() <= 100;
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

        if (phone == null) {
            return false;
        }

        return phone.matches("[6-9][0-9]{9}");
    }

    // Password validation
    private boolean isValidPassword(String password) {

        if (password == null || password.isBlank()) {
            return false;
        }

        return password.length() >= 8;
    }

    // Room number validation
    private boolean isValidRoomNumber(String roomNumber) {

        if (roomNumber == null || roomNumber.isBlank()) {
            return false;
        }

        return roomNumber.length() <= 10;
    }

    // Student registration
    public boolean registerStudent(Student student,
                                   String password) {

        if (student == null) {
            return false;
        }

        if (!isValidName(student.getName())) {
            System.out.println("Invalid student name.");
            return false;
        }

        if (!isValidEmail(student.getEmail())) {
            System.out.println("Invalid email address.");
            return false;
        }

        if (!isValidPhone(student.getPhone())) {
            System.out.println("Invalid phone number.");
            return false;
        }

        if (!isValidPassword(password)) {
            System.out.println("Password must contain at least 8 characters.");
            return false;
        }

        if (!isValidRoomNumber(student.getRoomNumber())) {
            System.out.println("Invalid room number.");
            return false;
        }

        Student existingStudent =
                studentDAO.getStudentByEmail(student.getEmail());

        if (existingStudent != null) {
            System.out.println("Email already registered.");
            return false;
        }

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        student.setPasswordHash(hashedPassword);

        return studentDAO.registerStudent(student);
    }

    // Student login
    public Student loginStudent(String email,
                                String password) {

        if (!isValidEmail(email) || password == null) {
            return null;
        }

        Student student =
                studentDAO.getStudentByEmail(email);

        if (student == null) {
            return null;
        }

        boolean validPassword =
                PasswordUtil.verifyPassword(
                        password,
                        student.getPasswordHash());

        if (validPassword) {
            return student;
        }

        return null;
    }

    // Retrieve student by ID
    public Student getStudentById(int studentId) {

        if (studentId <= 0) {
            return null;
        }

        return studentDAO.getStudentById(studentId);
    }

    // Retrieve all students
    public List<Student> getAllStudents() {

        return studentDAO.getAllStudents();
    }

    // Update student profile
    public boolean updateStudent(Student student) {

        if (student == null || student.getStudentId() <= 0) {
            return false;
        }

        if (!isValidName(student.getName())
                || !isValidPhone(student.getPhone())
                || !isValidRoomNumber(student.getRoomNumber())) {

            System.out.println("Invalid student details.");
            return false;
        }

        Student existingStudent =
                studentDAO.getStudentById(student.getStudentId());

        if (existingStudent == null) {
            System.out.println("Student not found.");
            return false;
        }

        return studentDAO.updateStudent(student);
    }
}
