package CONTROLLER;

import MODEL.KeHoachDAO;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "SavePlanServlet", value = "/SavePlanServlet")
public class SavePlanServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Thiết lập mã hóa UTF-8
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 1. Kiểm tra session đăng nhập của viên chức
        HttpSession session = request.getSession();
        VienChuc vc = (VienChuc) session.getAttribute("acc");

        if (vc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Lấy tham số năm học / học kỳ từ giao diện gửi lên
        String namHoc = request.getParameter("namhoc");
        if (namHoc == null || namHoc.trim().isEmpty()) {
            namHoc = "2025-2026/HK1"; // Giá trị mặc định nếu không truyền
        }

        // 3. Gọi DAO để khởi tạo kế hoạch mới (Bao gồm tạo kehoachvc và 3 mục chi tiết I, II, III)
        KeHoachDAO dao = new KeHoachDAO();
        dao.taoKeHoachMoi(vc.getMsvc(), namHoc);

        // 4. Điều hướng quay trở lại trang hiển thị kế hoạch đúng với học kỳ/năm học đó
        response.sendRedirect("KeHoachServlet?namhoc=" + java.net.URLEncoder.encode(namHoc, "UTF-8"));
    }
}