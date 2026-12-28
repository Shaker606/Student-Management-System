package com.learn.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean validate(String username, String password) throws Exception {
        if (username == null || password == null
                || username.trim().isEmpty() || password.isEmpty()) {
            return false;
        }

        String sql = "SELECT password FROM admin WHERE username = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return PasswordUtil.verify(password, rs.getString("password"));
                }
            }
        }
        return false;
    }
}