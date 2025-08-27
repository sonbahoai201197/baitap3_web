package vn.iotstar.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1) Hủy session nếu có
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate(); // giải phóng session trên server
        }

        // 2) Xóa cookie "username" (nếu có) bằng cách gửi cookie cùng tên với maxAge = 0
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("username".equals(c.getName())) {
                    Cookie del = new Cookie("username", "");
                    del.setMaxAge(0); // xóa
                    del.setPath(req.getContextPath());
                    resp.addCookie(del);
                }
            }
        }

        // 3) Quay về login
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
