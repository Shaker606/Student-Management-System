<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.learn.management.Student" %>
<%
  String keyword = (String) request.getAttribute("keyword");
  String safeKeyword = "";
  if (keyword != null) {
    safeKeyword = keyword.replace("&", "&amp;").replace("<", "&lt;")
                         .replace(">", "&gt;").replace("\"", "&quot;");
  }
  List<Student> students = (List<Student>) request.getAttribute("students");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Students</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <div class="d-flex align-items-center">
        <span class="text-white me-3">Welcome, <%= session.getAttribute("admin") %></span>
        <a href="fees" class="btn btn-outline-light btn-sm me-2">Fees</a>
        <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
      </div>
    </div>
  </nav>

  <div class="container">

    <%
      String msg = (String) session.getAttribute("message");
      if (msg != null) {
          session.removeAttribute("message");
    %>
    <div id="msgBox" class="alert alert-success py-2"><%= msg %></div>
    <script>
      setTimeout(function () {
        document.getElementById("msgBox").style.display = "none";
      }, 3000);
    </script>
    <% } %>

    <div class="d-flex justify-content-between align-items-center mb-3">
      <h4 class="mb-0">Student List</h4>
      <a href="students?action=new" class="btn btn-success">+ Add New Student</a>
    </div>

    <form action="students" method="get" class="row g-2 mb-3">
      <div class="col-md-7">
        <input type="text" name="keyword" class="form-control"
               placeholder="Search by student ID or name"
               value="<%= safeKeyword %>">
      </div>
      <div class="col-auto">
        <button type="submit" class="btn btn-primary">Search</button>
        <a href="students" class="btn btn-secondary">Clear</a>
      </div>
    </form>

    <% if (keyword != null) { %>
      <p class="text-muted">
        <%= students == null ? 0 : students.size() %> result(s) for "<strong><%= safeKeyword %></strong>"
      </p>
    <% } %>

    <div class="card shadow-sm">
      <div class="table-responsive">
        <table class="table table-striped table-hover align-middle mb-0">
          <thead class="table-dark">
            <tr>
              <th>Photo</th>
              <th>ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>Course</th>
              <th class="text-center">Actions</th>
            </tr>
          </thead>
          <tbody>
            <% if (students == null || students.isEmpty()) { %>
            <tr>
              <td colspan="6" class="text-center text-muted py-4">No students found</td>
            </tr>
            <% } else {
                 for (Student s : students) { %>
            <tr>
              <td>
                <img src="photo?id=<%= s.getId() %>" width="40" height="40" loading="lazy"
                     style="border-radius:50%;object-fit:cover" alt="">
              </td>
              <td><%= s.getId() %></td>
              <td><%= s.getName() %></td>
              <td><%= s.getEmail() %></td>
              <td><%= s.getCourse() %></td>
              <td class="text-center">
                <a href="students?action=edit&id=<%= s.getId() %>" class="btn btn-primary btn-sm">Edit</a>
                <a href="students?action=delete&id=<%= s.getId() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('Delete this student?')">Delete</a>
              </td>
            </tr>
            <%   }
               } %>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</body>
</html>