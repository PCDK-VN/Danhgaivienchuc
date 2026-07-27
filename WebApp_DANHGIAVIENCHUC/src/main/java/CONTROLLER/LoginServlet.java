package CONTROLLER;

import MODEL.VienChuc;
import MODEL.VienChucDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LoginServlet", value = "/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hỗ trợ gõ tiếng Việt không bị lỗi font
        request.setCharacterEncoding("UTF-8");

        String user = request.getParameter("txtUsername");
        String pass = request.getParameter("txtPassword");

        // Gọi DAO để check với Database XAMPP
        VienChucDAO dao = new VienChucDAO();
        VienChuc vc = dao.checkLogin(user, pass);

        if (vc != null) {
            // Đăng nhập THÀNH CÔNG: Lưu thông tin người dùng vào Session để dùng cho các trang sau
            HttpSession session = request.getSession();
            session.setAttribute("acc", vc);
            response.sendRedirect("index.jsp");
        } else {
            // Đăng nhập THẤT BẠI: Báo lỗi
            request.setAttribute("errorMessage", "Tài khoản hoặc mật khẩu không chính xác!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}