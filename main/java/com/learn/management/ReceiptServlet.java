package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/receipt")
public class ReceiptServlet extends HttpServlet {

    private final FeeDAO dao = new FeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int paymentId = Integer.parseInt(req.getParameter("id"));
            Payment payment = dao.getPayment(paymentId);
            if (payment == null) {
                resp.sendRedirect("fees");
                return;
            }

            FeeRecord record = dao.getSummaryById(payment.getStudentId());
            BigDecimal paidUpTo = dao.getPaidUpTo(payment.getStudentId(), paymentId);

            req.setAttribute("payment", payment);
            req.setAttribute("record", record);
            req.setAttribute("balanceAfter", record.getTotalFee().subtract(paidUpTo));
            req.getRequestDispatcher("receipt.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendRedirect("fees");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}