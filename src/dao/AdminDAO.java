package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Admin;

import util.DBConnection;
import util.DatabaseException;

public class AdminDAO {

    public Admin getAdminByEmail(String email) {

        String sql = "SELECT * FROM admins WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Admin admin = new Admin();

                    admin.setAdminId(rs.getInt("admin_id"));
                    admin.setName(rs.getString("name"));
                    admin.setEmail(rs.getString("email"));
                    admin.setPasswordHash(rs.getString("password_hash"));
                    admin.setCreatedAt(rs.getTimestamp("created_at"));

                    return admin;
                }
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve admin by email.", e);
        }

        return null;
    }
}