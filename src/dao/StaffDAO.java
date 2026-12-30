package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import model.Staff;

import util.DBConnection;
import util.DatabaseException;

public class StaffDAO {

    public boolean addStaff(Staff staff) {

        String sql = "INSERT INTO staff "
                + "(name, email, password_hash, phone, specialization) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, staff.getName());
            ps.setString(2, staff.getEmail());
            ps.setString(3, staff.getPasswordHash());
            ps.setString(4, staff.getPhone());
            ps.setString(5, staff.getSpecialization());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to register staff.", e);
        }
    }

    public Staff getStaffById(int staffId) {

        String sql = "SELECT * FROM staff WHERE staff_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, staffId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Staff staff = new Staff();

                    staff.setStaffId(rs.getInt("staff_id"));
                    staff.setName(rs.getString("name"));
                    staff.setEmail(rs.getString("email"));
                    staff.setPhone(rs.getString("phone"));
                    staff.setSpecialization(rs.getString("specialization"));
                    staff.setCreatedAt(rs.getTimestamp("created_at"));

                    return staff;
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve staff by ID.", e);
        }

        return null;
    }

    public Staff getStaffByEmail(String email) {

        String sql = "SELECT * FROM staff WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Staff staff = new Staff();

                    staff.setStaffId(rs.getInt("staff_id"));
                    staff.setName(rs.getString("name"));
                    staff.setEmail(rs.getString("email"));
                    staff.setPasswordHash(rs.getString("password_hash"));
                    staff.setPhone(rs.getString("phone"));
                    staff.setSpecialization(rs.getString("specialization"));
                    staff.setCreatedAt(rs.getTimestamp("created_at"));

                    return staff;
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve staff by email.", e);
        }

        return null;
    }

    public List<Staff> getAllStaff() {

        List<Staff> staffList = new ArrayList<>();

        String sql = "SELECT * FROM staff";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Staff staff = new Staff();

                staff.setStaffId(rs.getInt("staff_id"));
                staff.setName(rs.getString("name"));
                staff.setEmail(rs.getString("email"));
                staff.setPhone(rs.getString("phone"));
                staff.setSpecialization(rs.getString("specialization"));
                staff.setCreatedAt(rs.getTimestamp("created_at"));

                staffList.add(staff);
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve all staff.", e);
        }

        return staffList;
    }

    public boolean updateStaff(Staff staff) {

        String sql = "UPDATE staff "
                + "SET name = ?, phone = ?, specialization = ? "
                + "WHERE staff_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, staff.getName());
            ps.setString(2, staff.getPhone());
            ps.setString(3, staff.getSpecialization());
            ps.setInt(4, staff.getStaffId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to update staff details.", e);
        }
    }
}