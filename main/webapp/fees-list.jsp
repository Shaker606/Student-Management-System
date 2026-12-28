<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="com.learn.management.FeeRecord" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Fees</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <div>
        <a href="students" class="btn btn-outline-light btn-sm me-2">Students</a>
        <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
      </div>
    </div>
  </nav>

  <div class="container">
    <h4 class="mb-3">Fee Details</h4>
    <div class="card shadow-sm">
      <div class="table-responsive">
        <table class="table table-striped table-hover align-middle mb-0">
          <thead class="table-dark">
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Course</th>
              <th class="text-end">Fee payable (&#8377;)</th>
              <th class="text-end">Paid (&#8377;)</th>
              <th class="text-end">Balance (&#8377;)</th>
              <th>Status</th>
              <th class="text-center">Action</th>
            </tr>
          </thead>
          <tbody>
            <%
              List<FeeRecord> records = (List<FeeRecord>) request.getAttribute("records");
              BigDecimal sumFee = BigDecimal.ZERO;
              BigDecimal sumPaid = BigDecimal.ZERO;

              if (records == null || records.isEmpty()) {
            %>
            <tr>
              <td colspan="8" class="text-center text-muted py-4">No students found</td>
            </tr>
            <%
              } else {
                for (FeeRecord rec : records) {
                  sumFee = sumFee.add(rec.getTotalFee());
                  sumPaid = sumPaid.add(rec.getPaid());

                  String badge = "bg-secondary";
                  if ("Paid".equals(rec.getStatus())) {
                    badge = "bg-success";
                  } else if ("Pending".equals(rec.getStatus())) {
                    badge = "bg-warning text-dark";
                  }
            %>
            <tr>
              <td><%= rec.getId() %></td>
              <td><%= rec.getName() %></td>
              <td><%= rec.getCourse() %></td>
              <td class="text-end"><%= rec.getTotalFee() %></td>
              <td class="text-end"><%= rec.getPaid() %></td>
              <td class="text-end"><%= rec.getBalance() %></td>
              <td><span class="badge <%= badge %>"><%= rec.getStatus() %></span></td>
              <td class="text-center">
                <a href="fees?action=pay&id=<%= rec.getId() %>" class="btn btn-primary btn-sm">Manage</a>
              </td>
            </tr>
            <%
                }
              }
            %>
          </tbody>
          <tfoot class="table-light">
            <tr class="fw-bold">
              <td colspan="3">Total</td>
              <td class="text-end"><%= sumFee %></td>
              <td class="text-end"><%= sumPaid %></td>
              <td class="text-end"><%= sumFee.subtract(sumPaid) %></td>
              <td colspan="2"></td>
            </tr>
          </tfoot>
        </table>
      </div>
    </div>
  </div>
</body>
</html>