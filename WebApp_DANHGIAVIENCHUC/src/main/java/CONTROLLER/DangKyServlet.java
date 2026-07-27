package CONTROLLER;

import MODEL.TaiKhoanDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "DangKyServlet", value = "/DangKyServlet")
public class DangKyServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hỗ trợ tiếng Việt khi submit form
        request.setCharacterEncoding("UTF-8");

        String msvc = request.getParameter("msvc");
        String hoTen = request.getParameter("hoten");
        String tenDangNhap = request.getParameter("ten");
        String matKhau = request.getParameter("matkhau");
        String msDonVi = request.getParameter("msdonvi");
        String msChucVu = request.getParameter("mschucvu");

        TaiKhoanDAO dao = new TaiKhoanDAO();
        boolean isSuccess = dao.dangKyVienChuc(msvc, hoTen, tenDangNhap, matKhau, msDonVi, msChucVu);

        if (isSuccess) {
            response.sendRedirect("login.jsp?msg=success");
        } else {
            request.setAttribute("error", "Đăng ký thất bại! Vui lòng kiểm tra lại thông tin.");
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
        }
    }
}