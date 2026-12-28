package com.learn.management;

import java.math.BigDecimal;

public class FeeRecord {
    private int id;
    private String name, email, course;
    private BigDecimal totalFee = BigDecimal.ZERO;
    private BigDecimal paid = BigDecimal.ZERO;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public BigDecimal getTotalFee() { return totalFee; }
    public void setTotalFee(BigDecimal totalFee) { this.totalFee = totalFee; }
    public BigDecimal getPaid() { return paid; }
    public void setPaid(BigDecimal paid) { this.paid = paid; }

    public BigDecimal getBalance() { return totalFee.subtract(paid); }

    public String getStatus() {
        if (totalFee.signum() == 0) return "Not set";
        return getBalance().signum() <= 0 ? "Paid" : "Pending";
    }
}