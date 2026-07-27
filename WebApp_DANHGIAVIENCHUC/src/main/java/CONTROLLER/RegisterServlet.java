package CONTROLLER;

import MODEL.VienChucDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "RegisterServlet", value = "/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy dữ liệu từ các ô input trong file register.jsp
        String msvc = request.getParameter("txtMsvc");
        String hoTen = request.getParameter("txtHoTen");
        String username = request.getParameter("txtUsername");
        String password = request.getParameter("txtPassword");
        String donVi = request.getParameter("cbDonVi");
        String chucVu = request.getParameter("cbChucVu");

        // Gọi hàm dangKy trong DAO
        VienChucDAO dao = new VienChucDAO();
        boolean isSuccess = dao.dangKy(msvc, hoTen, username, password, donVi, chucVu);

        if (isSuccess) {
            // Đăng ký thành công -> Báo xanh và cho người dùng quay lại trang Đăng nhập
            request.setAttribute("successMessage", "Đăng ký thành công! Vui lòng đăng nhập.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            // Đăng ký thất bại (thường do trùng mã viên chức hoặc trùng tài khoản)
            request.setAttribute("errorMessage", "Đăng ký thất bại! Mã viên chức hoặc tài khoản đã tồn tại.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}