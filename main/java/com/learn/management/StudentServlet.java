package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/students")
@MultipartConfig(maxFileSize = 2 * 1024 * 1024, maxRequestSize = 3 * 1024 * 1024)
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("student-form.jsp").forward(req, resp);
                    break;

                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("student", dao.getById(id));
                    req.getRequestDispatcher("student-form.jsp").forward(req, resp);
                    break;

                case "delete":
                    int delId = Integer.parseInt(req.getParameter("id"));
                    String oldPhoto = dao.getPhoto(delId);
                    dao.delete(delId);
                    PhotoUtil.delete(oldPhoto);
                    req.getSession().setAttribute("message", "Student deleted successfully");
                    resp.sendRedirect("students");
                    break;

                default:
                    String keyword = req.getParameter("keyword");
                    if (keyword != null && !keyword.trim().isEmpty()) {
                        req.setAttribute("students", dao.search(keyword.trim()));
                        req.setAttribute("keyword", keyword.trim());
                    } else {
                        req.setAttribute("students", dao.getAll());
                    }
                    req.getRequestDispatcher("student-list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("id");
        String password = req.getParameter("password");
        boolean hasPassword = password != null && !password.isEmpty();

        Student s = new Student();
        s.setName(req.getParameter("name"));
        s.setEmail(req.getParameter("email"));
        s.setCourse(req.getParameter("course"));
        if (idStr != null && !idStr.isEmpty() && !idStr.equals("0")) {
            s.setId(Integer.parseInt(idStr));
        }

        String savedPhoto = null;

        try {
            if (hasPassword && password.length() < 6) {
                showFormError(req, resp, s, "Password must be at least 6 characters.");
                return;
            }

            savedPhoto = PhotoUtil.save(req.getPart("photo"));

            if (s.getId() == 0) {
                dao.add(s);
                if (hasPassword) {
                    dao.setPasswordByEmail(s.getEmail(), password);
                }
                if (savedPhoto != null) {
                    dao.setPhotoByEmail(s.getEmail(), savedPhoto);
                }
                req.getSession().setAttribute("message", "Student added successfully");
            } else {
                dao.update(s);
                if (hasPassword) {
                    dao.setPassword(s.getId(), password);
                }
                if (savedPhoto != null) {
                    String oldPhoto = dao.getPhoto(s.getId());
                    dao.setPhoto(s.getId(), savedPhoto);
                    PhotoUtil.delete(oldPhoto);
                }
                req.getSession().setAttribute("message", "Student updated successfully");
            }
            resp.sendRedirect("students");

        } catch (IllegalArgumentException e) {
            showFormError(req, resp, s, e.getMessage());

        } catch (SQLIntegrityConstraintViolationException e) {
            PhotoUtil.delete(savedPhoto);
            showFormError(req, resp, s, "This email already exists. Use a different email.");

        } catch (Exception e) {
            PhotoUtil.delete(savedPhoto);
            throw new ServletException(e);
        }
    }

    private void showFormError(HttpServletRequest req, HttpServletResponse resp,
                               Student s, String message) throws ServletException, IOException {
        req.setAttribute("error", message);
        req.setAttribute("student", s);
        req.getRequestDispatcher("student-form.jsp").forward(req, resp);
    }
}