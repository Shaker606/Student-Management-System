package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/my")
public class StudentPortalServlet extends HttpServlet {

    private final FeeDAO feeDao = new FeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Integer studentId = session == null ? null : (Integer) session.getAttribute("studentId");

        if (studentId == null) {
            resp.sendRedirect("students");
            return;
        }

        try {
            FeeRecord record = feeDao.getSummaryById(studentId);
            if (record == null) {
                session.invalidate();
                resp.sendRedirect("login");
                return;
            }
            req.setAttribute("record", record);
            req.setAttribute("payments", feeDao.getPayments(studentId));
            req.getRequestDispatcher("my-account.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}