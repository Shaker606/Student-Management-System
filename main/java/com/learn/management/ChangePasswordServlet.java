package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentId") == null) {
            resp.sendRedirect("students");
            return;
        }
        req.getRequestDispatcher("change-password.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("studentId") == null) {
            resp.sendRedirect("students");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");
        String current = req.getParameter("current");
        String newPass = req.getParameter("newPassword");
        String confirm = req.getParameter("confirm");

        String error = null;
        if (current == null || newPass == null || confirm == null) {
            error = "Please fill all fields.";
        } else if (newPass.length() < 6) {
            error = "New password must be at least 6 characters.";
        } else if (!newPass.equals(confirm)) {
            error = "New password and confirm password do not match.";
        } else if (newPass.equals(current)) {
            error = "New password must be different from the current password.";
        }

        try {
            if (error == null && !dao.changePassword(studentId, current, newPass)) {
                error = "Current password is incorrect.";
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }

        if (error != null) {
            req.setAttribute("error", error);
            req.getRequestDispatcher("change-password.jsp").forward(req, resp);
        } else {
            session.setAttribute("message", "Password changed successfully");
            resp.sendRedirect("my");
        }
    }
}