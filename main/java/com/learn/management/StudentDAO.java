package com.learn.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void add(Student s) throws Exception {
        String sql = "INSERT INTO students(Name,Email,Course) VALUES(?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.executeUpdate();
        }
    }

    public List<Student> getAll() throws Exception {
        List<Student> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                list.add(new Student(rs.getInt("id"), rs.getString("Name"),
                        rs.getString("Email"), rs.getString("Course")));
            }
        }
        return list;
    }

    public List<Student> search(String keyword) throws Exception {
        List<Student> list = new ArrayList<>();

        int idValue = -1;
        try {
            idValue = Integer.parseInt(keyword);
        } catch (NumberFormatException e) {
            // keyword is a name, not a number
        }

        String sql = "SELECT * FROM students WHERE id = ? OR Name LIKE ? LIMIT 100";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idValue);
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Student(rs.getInt("id"), rs.getString("Name"),
                            rs.getString("Email"), rs.getString("Course")));
                }
            }
        }
        return list;
    }

    public Student getById(int id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM students WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(rs.getInt("id"), rs.getString("Name"),
                            rs.getString("Email"), rs.getString("Course"));
                }
            }
        }
        return null;
    }

    public void update(Student s) throws Exception {
        String sql = "UPDATE students SET Name=?,Email=?,Course=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Student authenticate(String email, String password) throws Exception {
        String sql = "SELECT * FROM students WHERE Email=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String stored = rs.getString("password");
                    if (stored != null && !stored.isEmpty()
                            && PasswordUtil.verify(password, stored)) {
                        return new Student(rs.getInt("id"), rs.getString("Name"),
                                rs.getString("Email"), rs.getString("Course"));
                    }
                }
            }
        }
        return null;
    }

    public void setPassword(int id, String plainPassword) throws Exception {
        String sql = "UPDATE students SET password=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hash(plainPassword));
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void setPasswordByEmail(String email, String plainPassword) throws Exception {
        String sql = "UPDATE students SET password=? WHERE Email=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hash(plainPassword));
            ps.setString(2, email);
            ps.executeUpdate();
        }
    }

    public boolean changePassword(int id, String currentPassword, String newPassword) throws Exception {
        String stored = null;
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT password FROM students WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    stored = rs.getString("password");
                }
            }
        }
        if (stored == null || stored.isEmpty() || !PasswordUtil.verify(currentPassword, stored)) {
            return false;
        }
        setPassword(id, newPassword);
        return true;
    }

    public String getPhoto(int id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT photo FROM students WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("photo");
                }
            }
        }
        return null;
    }

    public void setPhoto(int id, String filename) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE students SET photo=? WHERE id=?")) {
            ps.setString(1, filename);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void setPhotoByEmail(String email, String filename) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE students SET photo=? WHERE Email=?")) {
            ps.setString(1, filename);
            ps.setString(2, email);
            ps.executeUpdate();
        }
    }
}