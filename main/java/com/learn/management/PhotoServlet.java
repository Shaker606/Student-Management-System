package com.learn.management;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@WebServlet("/photo")
public class PhotoServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    private static final String PLACEHOLDER =
        "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 100 100'>"
      + "<rect width='100' height='100' fill='#e9ecef'/>"
      + "<circle cx='50' cy='38' r='18' fill='#adb5bd'/>"
      + "<path d='M14 100 c0-26 16-40 36-40 s36 14 36 40z' fill='#adb5bd'/></svg>";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id;
        try {
            id = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        HttpSession session = req.getSession(false);
        boolean isAdmin = session != null && session.getAttribute("admin") != null;
        Object sid = session == null ? null : session.getAttribute("studentId");
        boolean ownPhoto = sid != null && sid.equals(id);

        if (!isAdmin && !ownPhoto) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        try {
            String filename = dao.getPhoto(id);
            Path file = PhotoUtil.resolve(filename);

            resp.setHeader("Cache-Control", "private, no-cache");
            resp.setHeader("X-Content-Type-Options", "nosniff");

            if (file != null && Files.exists(file)) {
                resp.setContentType(filename.endsWith(".png") ? "image/png" : "image/jpeg");
                resp.setContentLengthLong(Files.size(file));
                Files.copy(file, resp.getOutputStream());
            } else {
                resp.setContentType("image/svg+xml");
                resp.getOutputStream().write(PLACEHOLDER.getBytes(StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}