<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.learn.management.FeeRecord" %>
<%@ page import="com.learn.management.Payment" %>
<%
  FeeRecord rec = (FeeRecord) request.getAttribute("record");
  List<Payment> payments = (List<Payment>) request.getAttribute("payments");

  String feeMsg = (String) session.getAttribute("feeMessage");
  String feeErr = (String) session.getAttribute("feeError");
  session.removeAttribute("feeMessage");
  session.removeAttribute("feeError");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Manage Fee</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <div>
        <a href="fees" class="btn btn-outline-light btn-sm me-2">All Fees</a>
        <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
      </div>
    </div>
  </nav>

  <div class="container">

    <% if (feeMsg != null) { %>
      <div class="alert alert-success py-2"><%= feeMsg %></div>
    <% } %>
    <% if (feeErr != null) { %>
      <div class="alert alert-danger py-2"><%= feeErr %></div>
    <% } %>

    <h4 class="mb-1"><%= rec.getName() %></h4>
    <p class="text-muted mb-3"><%= rec.getCourse() %> &middot; <%= rec.getEmail() %></p>

    <div class="row g-3 mb-4">
      <div class="col-md-4">
        <div class="card shadow-sm">
          <div class="card-body">
            <div class="text-muted small">Fee payable</div>
            <div class="fs-4">&#8377; <%= rec.getTotalFee() %></div>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card shadow-sm">
          <div class="card-body">
            <div class="text-muted small">Paid</div>
            <div class="fs-4 text-success">&#8377; <%= rec.getPaid() %></div>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card shadow-sm">
          <div class="card-body">
            <div class="text-muted small">Balance due</div>
            <div class="fs-4 text-danger">&#8377; <%= rec.getBalance() %></div>
          </div>
        </div>
      </div>
    </div>

    <div class="row g-3 mb-4">
      <div class="col-md-6">
        <div class="card shadow-sm">
          <div class="card-body">
            <h6 class="mb-3">Set fee payable</h6>
            <form action="fees" method="post" class="row g-2">
              <input type="hidden" name="action" value="setfee">
              <input type="hidden" name="id" value="<%= rec.getId() %>">
              <div class="col">
                <input type="number" name="amount" class="form-control" step="0.01" min="0"
                       value="<%= rec.getTotalFee() %>" required>
              </div>
              <div class="col-auto">
                <button type="submit" class="btn btn-primary">Update</button>
              </div>
            </form>
          </div>
        </div>
      </div>

      <div class="col-md-6">
        <div class="card shadow-sm">
          <div class="card-body">
            <h6 class="mb-3">Add payment</h6>
            <% if (rec.getBalance().signum() > 0) { %>
            <form action="fees" method="post" class="row g-2">
              <input type="hidden" name="action" value="pay">
              <input type="hidden" name="id" value="<%= rec.getId() %>">
              <div class="col-5">
                <input type="number" name="amount" class="form-control" step="0.01"
                       min="0.01" max="<%= rec.getBalance() %>" placeholder="Amount" required>
              </div>
              <div class="col-4">
                <select name="mode" class="form-select">
                  <option>Cash</option>
                  <option>UPI</option>
                  <option>Card</option>
                  <option>Net Banking</option>
                </select>
              </div>
              <div class="col-3">
                <button type="submit" class="btn btn-success w-100">Pay</button>
              </div>
            </form>
            <% } else { %>
              <div class="text-muted">Nothing due. Set the fee payable first, or the fee is fully paid.</div>
            <% } %>
          </div>
        </div>
      </div>
    </div>

    <h6 class="mb-2">Payment history</h6>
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