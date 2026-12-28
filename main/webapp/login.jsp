<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  String role = (String) request.getAttribute("role");
  if (role == null) { role = "admin"; }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login | Student Management System</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body {
      min-height: 100vh;
      background: linear-gradient(135deg, #1e3c72 0%, #2a5298 50%, #6a85b6 100%);
    }
    .login-card {
      border: 0;
      border-radius: 16px;
      box-shadow: 0 15px 40px rgba(0, 0, 0, 0.3);
    }
    .brand-badge {
      width: 64px;
      height: 64px;
      border-radius: 50%;
      background: #2a5298;
      color: #fff;
      font-size: 26px;
      font-weight: 600;
      display: flex;
      align-items: center;
      justify-content: center;
      margin: 0 auto 12px;
    }
    .form-control, .form-select, .btn { border-radius: 10px; }
    .form-control:focus { box-shadow: 0 0 0 0.2rem rgba(42, 82, 152, 0.25); border-color: #2a5298; }
    .btn-primary { background: #2a5298; border-color: #2a5298; padding: 10px; }
    .btn-primary:hover { background: #1e3c72; border-color: #1e3c72; }
    .btn-outline-primary { color: #2a5298; border-color: #2a5298; }
    .btn-check:checked + .btn-outline-primary { background: #2a5298; border-color: #2a5298; color: #fff; }
    .btn-outline-primary:hover { background: #e8eef8; color: #1e3c72; }
  </style>
</head>
<body>
  <div class="container">
    <div class="row justify-content-center align-items-center" style="min-height:100vh">
      <div class="col-11 col-sm-8 col-md-5 col-lg-4">
        <div class="card login-card">
          <div class="card-body p-4 p-md-5">

            <div class="text-center mb-4">
              <div class="brand-badge">SM</div>
              <h4 class="mb-1">Student Management</h4>
              <div class="text-muted small">Sign in to continue</div>
            </div>

            <%
              String logoutMsg = (String) session.getAttribute("logoutMessage");
              if (logoutMsg != null) {
                  session.removeAttribute("logoutMessage");
            %>
            <div id="logoutBox" class="alert alert-success py-2 small"><%= logoutMsg %></div>
            <script>
              setTimeout(function () {
                var box = document.getElementById("logoutBox");
                if (box) { box.style.display = "none"; }
              }, 3000);
            </script>
            <% } %>

            <% if (request.getAttribute("error") != null) { %>
              <div class="alert alert-danger py-2 small"><%= request.getAttribute("error") %></div>
            <% } %>

            <form action="login" method="post" id="loginForm">

              <div class="btn-group w-100 mb-4" role="group" aria-label="Login as">
                <input type="radio" class="btn-check" name="role" id="roleAdmin" value="admin"
                       autocomplete="off" <%= "admin".equals(role) ? "checked" : "" %>>
                <label class="btn btn-outline-primary" for="roleAdmin">Admin</label>

                <input type="radio" class="btn-check" name="role" id="roleStudent" value="student"
                       autocomplete="off" <%= "student".equals(role) ? "checked" : "" %>>
                <label class="btn btn-outline-primary" for="roleStudent">Student</label>
              </div>

              <div class="mb-3">
                <label class="form-label" id="userLabel">Username</label>
                <input type="text" name="username" id="username" class="form-control"
                       placeholder="Enter username" required>
              </div>

              <div class="mb-4">
                <label class="form-label">Password</label>
                <div class="input-group">
                  <input type="password" name="password" id="password" class="form-control"
                         placeholder="Enter password" required style="border-radius:10px 0 0 10px">
                  <button type="button" class="btn btn-outline-secondary" id="togglePwd"
                          style="border-radius:0 10px 10px 0">Show</button>
                </div>
              </div>

              <button type="submit" class="btn btn-primary w-100" id="loginBtn">Login</button>
            </form>

            <div class="text-center text-muted small mt-4" id="hint">
              Admin sign in
            </div>

          </div>
        </div>
      </div>
    </div>
  </div>

  <script>
    var adminRadio = document.getElementById("roleAdmin");
    var studentRadio = document.getElementById("roleStudent");
    var userLabel = document.getElementById("userLabel");
    var username = document.getElementById("username");
    var hint = document.getElementById("hint");

    function updateRole() {
      if (studentRadio.checked) {
        userLabel.textContent = "Student email";
        username.placeholder = "Enter your email";
        username.type = "email";
        hint.textContent = "Students: use your email and the password given by the admin";
      } else {
        userLabel.textContent = "Username";
        username.placeholder = "Enter username";
        username.type = "text";
        hint.textContent = "Admin sign in";
      }
    }
    adminRadio.addEventListener("change", updateRole);
    studentRadio.addEventListener("change", updateRole);
    updateRole();

    var pwd = document.getElementById("password");
    var toggle = document.getElementById("togglePwd");
    toggle.addEventListener("click", function () {
      var show = pwd.type === "password";
      pwd.type = show ? "text" : "password";
      toggle.textContent = show ? "Hide" : "Show";
    });

    document.getElementById("loginForm").addEventListener("submit", function () {
      var btn = document.getElementById("loginBtn");
      btn.disabled = true;
      btn.textContent = "Signing in...";
    });
  </script>
</body>
</html>