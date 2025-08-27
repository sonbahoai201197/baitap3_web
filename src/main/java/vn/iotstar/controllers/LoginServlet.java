package vn.iotstar.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
@WebServlet("/login") => servlet sẽ xử lý URL: .../yourContext/login
*/
@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Hiển thị trang Login.html
        req.getRequestDispatcher("/Login.html").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");
        // Lấy dữ liệu từ form
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        String remember = req.getParameter("remember"); // "yes" nếu được tick

        // Tài khoản demo (theo giáo trình của thầy)
        if ("trung".equals(user) && "123".equals(pass)) {
            // 1) Tạo session và lưu user vào session
            HttpSession session = req.getSession(true); // tạo session nếu chưa có
            session.setAttribute("user", user);
            // đặt thời gian sống session (tính bằng giây), ví dụ 30 phút:
            session.setMaxInactiveInterval(30 * 60);

            // 2) Nếu user chọn "remember", tạo cookie lưu username (7 ngày)
            if ("yes".equals(remember)) {
                Cookie cookie = new Cookie("username", user);
                cookie.setMaxAge(7 * 24 * 60 * 60); // 7 ngày
                cookie.setPath(req.getContextPath()); // quan trọng để cookie áp dụng cho app
                resp.addCookie(cookie);
            }

            // 3) Redirect đến trang hello
            resp.sendRedirect(req.getContextPath() + "/hello");
        } else {
            // Sai credentials -> quay lại login (có thể thêm message)
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
