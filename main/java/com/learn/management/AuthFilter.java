package com.learn.management;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // Stop the browser from keeping copies of pages (fixes the Back button problem)
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        String path = req.getRequestURI().substring(req.getContextPath().length());
        HttpSession session = req.getSession(false);

        boolean isAdmin = session != null && session.getAttribute("admin") != null;
        boolean isStudent = session != null && session.getAttribute("studentId") != null;
        boolean publicPage = path.equals("/login") || path.equals("/login.jsp");

        if (publicPage || isAdmin) {
            chain.doFilter(request, response);
        } else if (isStudent) {
            boolean allowed = path.equals("/my") || path.equals("/receipt")
                    || path.equals("/logout") || path.equals("/change-password")
                    || path.equals("/photo");
            if (allowed) {
                chain.doFilter(request, response);
            } else {
                resp.sendRedirect(req.getContextPath() + "/my");
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}