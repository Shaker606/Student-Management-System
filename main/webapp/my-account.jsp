<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.learn.management.FeeRecord" %>
<%@ page import="com.learn.management.Payment" %>
<%
  FeeRecord rec = (FeeRecord) request.getAttribute("record");
  List<Payment> payments = (List<Payment>) request.getAttribute("payments");

  String msg = (String) session.getAttribute("message");
  session.removeAttribute("message");

  String badge = "bg-secondary";
  if ("Paid".equals(rec.getStatus())) {
    badge = "bg-success";
  } else if ("Pending".equals(rec.getStatus())) {
    badge = "bg-warning text-dark";
  }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>My Account</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <div class="d-flex align-items-center">
        <span class="text-white me-3">Welcome, <%= rec.getName() %></span>
        <a href="change-password" class="btn btn-outline-light btn-sm me-2">Change Password</a>
        <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
      </div>
    </div>
  </nav>

  <div class="container">

    <% if (msg != null) { %>
    <div id="msgBox" class="alert alert-success py-2"><%= msg %></div>
    <script>
      setTimeout(function () {
        document.getElementById("msgBox").style.display = "none";
      }, 3000);
    </script>
    <% } %>

    <div class="card shadow-sm mb-4">
      <div class="card-body">
        <div class="d-flex align-items-center">
          <img src="photo?id=<%= rec.getId() %>" width="96" height="96"
               class="rounded-circle me-4" style="object-fit:cover" alt="My photo">
          <div class="flex-grow-1">
            <h5 class="mb-3">My Details
              <span class="badge <%= badge %>">Fee: <%= rec.getStatus() %></span>
            </h5>
            <div class="row">
              <div class="col-md-3"><div class="text-muted small">Student ID</div><div><%= rec.getId() %></div></div>
              <div class="col-md-3"><div class="text-muted small">Name</div><div><%= rec.getName() %></div></div>
              <div class="col-md-3"><div class="text-muted small">Email</div><div><%= rec.getEmail() %></div></div>
              <div class="col-md-3"><div class="text-muted small">Course</div><div><%= rec.getCourse() %></div></div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="row g-3 mb-4">
      <div class="col-md-4">
        <div class="card shadow-sm"><div class="card-body">
          <div class="text-muted small">Fee payable</div>
          <div class="fs-4">&#8377; <%= rec.getTotalFee() %></div>
        </div></div>
      </div>
      <div class="col-md-4">
        <div class="card shadow-sm"><div class="card-body">
          <div class="text-muted small">Paid</div>
          <div class="fs-4 text-success">&#8377; <%= rec.getPaid() %></div>
        </div></div>
      </div>
      <div class="col-md-4">
        <div class="card shadow-sm"><div class="card-body">
          <div class="text-muted small">Balance due</div>
          <div class="fs-4 text-danger">&#8377; <%= rec.getBalance() %></div>
        </div></div>
      </div>
    </div>

    <h6 class="mb-2">My payments</h6>
    <div class="card shadow-sm">
      <table class="table table-striped mb-0">
        <thead class="table-dark">
          <tr>
            <th>#</th>
            <th>Date</th>
            <th>Mode</th>
            <th class="text-end">Amount (&#8377;)</th>
            <th class="text-center">Receipt</th>
          </tr>
        </thead>
        <tbody>
          <% if (payments == null || payments.isEmpty()) { %>
          <tr>
            <td colspan="5" class="text-center text-muted py-3">No payments yet</td>
          </tr>
          <% } else {
               for (Payment pay : payments) { %>
          <tr>
            <td><%= pay.getId() %></td>
            <td><%= pay.getPaymentDate() %></td>
            <td><%= pay.getMode() %></td>
            <td class="text-end"><%= pay.getAmount() %></td>
            <td class="text-center">
              <a href="receipt?id=<%= pay.getId() %>" target="_blank" class="btn btn-outline-primary btn-sm">View</a>
            </td>
          </tr>
          <%   }
             } %>
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>