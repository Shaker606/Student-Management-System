package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {
	    HttpSession session = req.getSession(false);
	    if (session != null) {
	        session.invalidate();
	    }

	    HttpSession newSession = req.getSession(true);
	    newSession.setAttribute("logoutMessage", "You have been logged out successfully");

	    resp.sendRedirect("login");
	}
}