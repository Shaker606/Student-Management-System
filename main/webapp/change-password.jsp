<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Change Password</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <div>
        <a href="my" class="btn btn-outline-light btn-sm me-2">My Account</a>
        <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
      </div>
    </div>
  </nav>

  <div class="container">
    <div class="row justify-content-center">
      <div class="col-md-5">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <h4 class="mb-4">Change Password</h4>

            <% if (request.getAttribute("error") != null) { %>
              <div class="alert alert-danger py-2"><%= request.getAttribute("error") %></div>
            <% } %>

            <form action="change-password" method="post">
              <div class="mb-3">
                <label class="form-label">Current password</label>
                <input type="password" name="current" class="form-control" required>
              </div>
              <div class="mb-3">
                <label class="form-label">New password</label>
                <input type="password" name="newPassword" class="form-control" minlength="6" required>
              </div>
              <div class="mb-3">
                <label class="form-label">Confirm new password</label>
                <input type="password" name="confirm" class="form-control" minlength="6" required>
              </div>
              <button type="submit" class="btn btn-primary">Change password</button>
              <a href="my" class="btn btn-secondary">Cancel</a>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</body>
</html>