<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Student Form</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
      <span class="navbar-brand mb-0 h1">Student Management System</span>
      <a href="logout" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
  </nav>

  <div class="container">
    <div class="row justify-content-center">
      <div class="col-md-6">
        <div class="card shadow-sm">
          <div class="card-body p-4">

            <h4 class="mb-4">${student == null || student.id == 0 ? "Add" : "Edit"} Student</h4>

            <% if (request.getAttribute("error") != null) { %>
              <div class="alert alert-danger py-2"><%= request.getAttribute("error") %></div>
            <% } %>

            <form action="students" method="post" enctype="multipart/form-data">
              <input type="hidden" name="id" value="${student != null && student.id != 0 ? student.id : ''}">

              <div class="d-flex align-items-center mb-3">
                <img id="preview"
                     src="photo?id=${student != null ? student.id : 0}"
                     width="90" height="90" class="rounded-circle me-3"
                     style="object-fit:cover" alt="Photo">
                <div class="flex-grow-1">
                  <label class="form-label mb-1">Student photo</label>
                  <input type="file" name="photo" id="photoInput" class="form-control"
                         accept="image/png,image/jpeg">
                  <div class="form-text">JPG or PNG, up to 2 MB. Leave empty to keep the current photo.</div>
                </div>
              </div>

              <div class="mb-3">
                <label class="form-label">Name</label>
                <input type="text" name="name" class="form-control" value="${student.name}" required>
              </div>

              <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" value="${student.email}" required>
              </div>

              <div class="mb-3">
                <label class="form-label">Course</label>
                <input type="text" name="course" class="form-control" value="${student.course}" required>
              </div>

              <div class="mb-3">
                <label class="form-label">Student login password</label>
                <input type="password" name="password" class="form-control" minlength="6"
                       placeholder="Leave blank to keep unchanged">
                <div class="form-text">
                  The student logs in with their email and this password (minimum 6 characters).
                </div>
              </div>

              <button type="submit" class="btn btn-primary">Save</button>
              <a href="students" class="btn btn-secondary">Cancel</a>
            </form>

          </div>
        </div>
      </div>
    </div>
  </div>

  <script>
    var input = document.getElementById("photoInput");
    var preview = document.getElementById("preview");
    input.addEventListener("change", function () {
      var file = input.files[0];
      if (!file) { return; }
      if (file.size > 2 * 1024 * 1024) {
        alert("Photo must be 2 MB or smaller.");
        input.value = "";
        return;
      }
      preview.src = URL.createObjectURL(file);
    });
  </script>
</body>
</html>