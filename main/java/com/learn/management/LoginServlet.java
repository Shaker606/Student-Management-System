package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String role = req.getParameter("role");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            if ("student".equals(role)) {
                Student st = studentDAO.authenticate(username == null ? "" : username.trim(), password);
                if (st != null) {
                    HttpSession session = req.getSession(true);
                    session.setAttribute("studentId", st.getId());
                    session.setAttribute("studentName", st.getName());
                    session.setAttribute("message", "Login successful! Welcome, " + st.getName());
                    session.setMaxInactiveInterval(30 * 60);
                    resp.sendRedirect("my");
                    return;
                }
            } else {
                if (userDAO.validate(username, password)) {
                    HttpSession session = req.getSession(true);
                    session.setAttribute("admin", username);
                    session.setAttribute("message", "Login successful! Welcome, " + username);
                    session.setMaxInactiveInterval(30 * 60);
                    resp.sendRedirect("students");
                    return;
                }
            }

            req.setAttribute("role", role);
            req.setAttribute("error", "Invalid username or password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}