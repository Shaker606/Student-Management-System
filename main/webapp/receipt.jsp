<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="com.learn.management.FeeRecord" %>
<%@ page import="com.learn.management.Payment" %>
<%
  Payment pay = (Payment) request.getAttribute("payment");
  FeeRecord rec = (FeeRecord) request.getAttribute("record");
  BigDecimal balanceAfter = (BigDecimal) request.getAttribute("balanceAfter");
  String receiptNo = String.format("RCPT-%05d", pay.getId());
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Receipt <%= receiptNo %></title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    .student-photo {
      width: 100px;
      height: 125px;
      object-fit: cover;
      border: 1px solid #adb5bd;
      border-radius: 6px;
    }
    @media print {
      .no-print { display: none !important; }
      body { background: #fff !important; }
      .receipt { box-shadow: none !important; border: 1px solid #000 !important; }
    }
  </style>
</head>
<body class="bg-light">
  <div class="container py-4" style="max-width:640px">

    <div class="no-print mb-3 d-flex justify-content-between">
      <a href="<%= session.getAttribute("studentId") != null ? "my" : "fees?action=pay&id=" + rec.getId() %>"
         class="btn btn-secondary btn-sm">Back</a>
      <button type="button" class="btn btn-primary btn-sm" onclick="window.print()">Print / Save as PDF</button>
    </div>

    <div class="card shadow receipt">
      <div class="card-body p-4">

        <div class="text-center mb-3">
          <h4 class="mb-0">Student Management System</h4>
          <div class="text-muted">Fee Payment Receipt</div>
        </div>
        <hr>

        <div class="d-flex justify-content-between mb-3">
          <div><span class="text-muted">Receipt no:</span> <strong><%= receiptNo %></strong></div>
          <div><span class="text-muted">Date:</span> <strong><%= pay.getPaymentDate() %></strong></div>
        </div>

        <div class="d-flex align-items-start mb-3">
          <div class="flex-grow-1">
            <table class="table table-borderless mb-0">
              <tr><td class="text-muted" style="width:38%">Student name</td><td><%= rec.getName() %></td></tr>
              <tr><td class="text-muted">Student ID</td><td><%= rec.getId() %></td></tr>
              <tr><td class="text-muted">Course</td><td><%= rec.getCourse() %></td></tr>
              <tr><td class="text-muted">Email</td><td><%= rec.getEmail() %></td></tr>
              <tr><td class="text-muted">Payment mode</td><td><%= pay.getMode() %></td></tr>
            </table>
          </div>
          <img src="<%= request.getContextPath() %>/photo?id=<%= rec.getId() %>" class="student-photo ms-3" alt="Student photo">
        </div>

        <table class="table table-bordered mb-3">
          <tr>
            <td>Fee payable</td>
            <td class="text-end">&#8377; <%= rec.getTotalFee() %></td>
          </tr>
          <tr class="table-success">
            <td><strong>Amount paid now</strong></td>
            <td class="text-end"><strong>&#8377; <%= pay.getAmount() %></strong></td>
          </tr>
          <tr>
            <td>Balance after this payment</td>
            <td class="text-end">&#8377; <%= balanceAfter %></td>
          </tr>
        </table>

        <div class="d-flex justify-content-between align-items-end mt-5">
          <div class="text-muted small">This is a computer-generated receipt.</div>
          <div class="text-center">
            <div style="border-top:1px solid #000; width:160px"></div>
            <div class="small">Authorised signature</div>
          </div>
        </div>

      </div>
    </div>
  </div>
</body>
</html>