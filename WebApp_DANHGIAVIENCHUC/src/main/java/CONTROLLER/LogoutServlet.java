package CONTROLLER;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LogoutServlet", value = "/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Lấy phiên làm việc hiện tại
        HttpSession session = request.getSession();

        // 2. Xóa sạch mọi thứ đang lưu (Đăng xuất)
        session.invalidate();

        // 3. Đá về trang đăng nhập
        response.sendRedirect("login.jsp");
    }
}