package CONTROLLER;

import MODEL.ChiTietKeHoach;
import MODEL.KeHoachDAO;
import MODEL.VienChuc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "KeHoachServlet", value = "/KeHoachServlet")
public class KeHoachServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        VienChuc vc = (VienChuc) session.getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        String namhoc = request.getParameter("namhoc");
        if (namhoc == null || namhoc.isEmpty()) {
            namhoc = "2026-2027/HK1";
        }

        KeHoachDAO dao = new KeHoachDAO();
        String maKH = dao.getMaKeHoach(vc.getMsvc(), namhoc);

        // NẾU NGƯỜI DÙNG BẤM NÚT "THÊM KẾ HOẠCH" TRÊN GIAO DIỆN
        String action = request.getParameter("action");
        if ("create".equals(action) && maKH == null) {
            dao.taoKeHoachMoi(vc.getMsvc(), namhoc);
            // Tạo xong thì load lại trang với đúng năm học đó
            response.sendRedirect("KeHoachServlet?namhoc=" + namhoc);
            return;
        }

        // KIỂM TRA ĐỂ BÁO RA GIAO DIỆN
        if (maKH == null) {
            // Chưa có kế hoạch -> Gửi cờ (flag) báo hiệu chưa có
            request.setAttribute("chuaCoKeHoach", true);
        } else {
            // Đã có kế hoạch -> Kéo danh sách lên
            List<ChiTietKeHoach> list = dao.getDanhSachCongViec(vc.getMsvc(), namhoc);
            request.setAttribute("listPlan", list);
        }

        request.setAttribute("namhoc", namhoc);
        request.getRequestDispatcher("kehoach.jsp").forward(request, response);
    }
}