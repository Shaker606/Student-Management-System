package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/fees")
public class FeeServlet extends HttpServlet {

    private final FeeDAO dao = new FeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("pay".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                FeeRecord record = dao.getSummaryById(id);
                if (record == null) {
                    resp.sendRedirect("fees");
                    return;
                }
                req.setAttribute("record", record);
                req.setAttribute("payments", dao.getPayments(id));
                req.getRequestDispatcher("fee-form.jsp").forward(req, resp);
            } else {
                req.setAttribute("records", dao.getSummary());
                req.getRequestDispatcher("fees-list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr = req.getParameter("id");
        HttpSession session = req.getSession();

        try {
            int studentId = Integer.parseInt(idStr);
            BigDecimal amount = new BigDecimal(req.getParameter("amount").trim());
            FeeRecord record = dao.getSummaryById(studentId);

            if (record == null) {
                session.setAttribute("feeError", "Student not found");
            } else if ("setfee".equals(action)) {
                if (amount.signum() < 0) {
                    session.setAttribute("feeError", "Fee payable cannot be negative");
                } else if (amount.compareTo(record.getPaid()) < 0) {
                    session.setAttribute("feeError", "Fee payable cannot be less than the amount already paid");
                } else {
                    dao.setTotalFee(studentId, amount);
                    session.setAttribute("feeMessage", "Fee payable updated successfully");
                }
            } else if ("pay".equals(action)) {
                if (amount.signum() <= 0) {
                    session.setAttribute("feeError", "Enter an amount greater than 0");
                } else if (amount.compareTo(record.getBalance()) > 0) {
                    session.setAttribute("feeError", "Amount is more than the balance due");
                } else {
                    dao.addPayment(studentId, amount, req.getParameter("mode"));
                    session.setAttribute("feeMessage", "Payment recorded successfully");
                }
            }
        } catch (NumberFormatException e) {
            session.setAttribute("feeError", "Enter a valid amount");
        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("fees?action=pay&id=" + idStr);
    }
}