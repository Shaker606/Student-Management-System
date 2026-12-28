package com.learn.management;

import java.math.BigDecimal;
import java.sql.Date;

public class Payment {
    private int id;
    private int studentId;
    private BigDecimal amount;
    private Date paymentDate;
    private String mode;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
}