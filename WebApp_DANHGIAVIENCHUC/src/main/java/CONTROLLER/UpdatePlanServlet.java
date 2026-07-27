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

@WebServlet(name = "UpdatePlanServlet", value = "/UpdatePlanServlet")
public class UpdatePlanServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Thiết lập utf-8 để không bị lỗi font tiếng Việt khi lưu vào Database
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        VienChuc vc = (VienChuc) session.getAttribute("acc");
        if (vc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Lấy các tham số từ form gửi lên
        String idStr = request.getParameter("id");
        String namhoc = request.getParameter("namhoc");

        String muc = request.getParameter("muc");
        String congviec = request.getParameter("congviec");
        String kehoachthuchien = request.getParameter("kehoachthuchien");
        String chitieu = request.getParameter("chitieu");
        String thoigiankh = request.getParameter("thoigiankh");
        String sanphamkh = request.getParameter("sanphamkh");
        String ghichu = request.getParameter("ghichu");
        // Nếu checkbox kiểm tra được tích, nó gửi lên "1", ngược lại gửi null
        String kiemtra = request.getParameter("kiemtra") != null ? "1" : "0";

        KeHoachDAO dao = new KeHoachDAO();
        int id = 0;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        if (id == 0) {
            // TRƯỜNG HỢP 1: THÊM MỚI (id = 0)
            // Cần lấy mskhvc (Mã số kế hoạch) của viên chức trong năm học này
            String mskhvc = dao.getMaKeHoach(vc.getMsvc(), namhoc);
            if (mskhvc != null) {
                dao.insertCongViec(mskhvc, muc, congviec, kehoachthuchien, chitieu, thoigiankh, sanphamkh, ghichu, kiemtra);
            }
        } else {
            // TRƯỜNG HỢP 2: CẬP NHẬT DỮ LIỆU CŨ (id > 0)
            dao.updateCongViec(id, muc, congviec, kehoachthuchien, chitieu, thoigiankh, sanphamkh, ghichu, kiemtra);
        }

        // Lưu xong thì load lại đúng trang Kế Hoạch của năm học đó
        response.sendRedirect("KeHoachServlet?namhoc=" + namhoc);
    }
}