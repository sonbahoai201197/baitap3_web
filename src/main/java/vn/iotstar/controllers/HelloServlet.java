package vn.iotstar.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");

        // 1) Thử lấy user từ session (không tạo session mới)
        HttpSession session = req.getSession(false);
        String name = null;
        if (session != null) {
            Object u = session.getAttribute("user");
            if (u != null) {
                name = u.toString();
            }
        }

        // 2) Nếu không có trong session -> thử đọc cookie (remember me)
        if (name == null) {
            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    if ("username".equals(c.getName())) {
                        name = c.getValue();
                        // tạo session mới từ cookie để người dùng không bị kick ngay
                        HttpSession newSession = req.getSession(true);
                        newSession.setAttribute("user", name);
                        newSession.setMaxInactiveInterval(30 * 60);
                        break;
                    }
                }
            }
        }

        // 3) Nếu vẫn null -> quay về login
        if (name == null || name.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // 4) Hiển thị chào và link logout
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            out.println("<title>Hello</title></head><body>");
            out.println("<h1>Xin chào, " + name + "</h1>");
            out.println("<p><a href='" + req.getContextPath() + "/logout'>Đăng xuất</a></p>");
            out.println("</body></html>");
        }
    }
}
