package com.learn.management;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {

    private static final String SUMMARY_SQL =
        "SELECT s.id, s.Name, s.Email, s.Course, s.total_fee, " +
        "COALESCE(SUM(p.amount), 0) AS paid " +
        "FROM students s LEFT JOIN payments p ON p.student_id = s.id ";
    private static final String GROUP_SQL =
        " GROUP BY s.id, s.Name, s.Email, s.Course, s.total_fee";

    private FeeRecord map(ResultSet rs) throws SQLException {
        FeeRecord r = new FeeRecord();
        r.setId(rs.getInt("id"));
        r.setName(rs.getString("Name"));
        r.setEmail(rs.getString("Email"));
        r.setCourse(rs.getString("Course"));
        r.setTotalFee(rs.getBigDecimal("total_fee"));
        r.setPaid(rs.getBigDecimal("paid"));
        return r;
    }

    public List<FeeRecord> getSummary() throws Exception {
        List<FeeRecord> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(SUMMARY_SQL + GROUP_SQL + " ORDER BY s.id")) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public FeeRecord getSummaryById(int id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SUMMARY_SQL + "WHERE s.id=?" + GROUP_SQL)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        }
        return null;
    }

    public void setTotalFee(int studentId, BigDecimal amount) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE students SET total_fee=? WHERE id=?")) {
            ps.setBigDecimal(1, amount);
            ps.setInt(2, studentId);
            ps.executeUpdate();
        }
    }

    public void addPayment(int studentId, BigDecimal amount, String mode) throws Exception {
        String sql = "INSERT INTO payments(student_id, amount, payment_date, mode) VALUES(?,?,CURRENT_DATE,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setBigDecimal(2, amount);
            ps.setString(3, mode);
            ps.executeUpdate();
        }
    }

    public List<Payment> getPayments(int studentId) throws Exception {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT id, student_id, amount, payment_date, mode FROM payments WHERE student_id=? ORDER BY id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapPayment(rs));
                }
            }
        }
        return list;
    }

    public Payment getPayment(int paymentId) throws Exception {
        String sql = "SELECT id, student_id, amount, payment_date, mode FROM payments WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, paymentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapPayment(rs);
                }
            }
        }
        return null;
    }

    public BigDecimal getPaidUpTo(int studentId, int paymentId) throws Exception {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments WHERE student_id=? AND id<=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, paymentId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getBigDecimal(1);
            }
        }
    }

    private Payment mapPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setId(rs.getInt("id"));
        p.setStudentId(rs.getInt("student_id"));
        p.setAmount(rs.getBigDecimal("amount"));
        p.setPaymentDate(rs.getDate("payment_date"));
        p.setMode(rs.getString("mode"));
        return p;
    }
}