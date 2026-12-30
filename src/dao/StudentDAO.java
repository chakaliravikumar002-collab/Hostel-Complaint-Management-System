package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import model.Student;

import util.DBConnection;
import util.DatabaseException;

public class StudentDAO {

    public boolean registerStudent(Student student) {

        String sql = "INSERT INTO students "
                + "(name, email, password_hash, phone, room_number) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPasswordHash());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getRoomNumber());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to register student.", e);
        }
    }

    public Student getStudentByEmail(String email) {

        String sql = "SELECT * FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Student student = new Student();

                    student.setStudentId(rs.getInt("student_id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    student.setPasswordHash(rs.getString("password_hash"));
                    student.setPhone(rs.getString("phone"));
                    student.setRoomNumber(rs.getString("room_number"));

                    return student;
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve student by email.", e);
        }

        return null;
    }

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setRoomNumber(rs.getString("room_number"));

                students.add(student);
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve all students.", e);
        }

        return students;
    }

    public Student getStudentById(int studentId) {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Student student = new Student();

                    student.setStudentId(rs.getInt("student_id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    student.setPhone(rs.getString("phone"));
                    student.setRoomNumber(rs.getString("room_number"));

                    return student;
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve student by ID.", e);
        }

        return null;
    }

    public boolean updateStudent(Student student) {

        String sql = "UPDATE students "
                + "SET name = ?, phone = ?, room_number = ? "
                + "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getPhone());
            ps.setString(3, student.getRoomNumber());
            ps.setInt(4, student.getStudentId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to update student details.", e);
        }
    }
}