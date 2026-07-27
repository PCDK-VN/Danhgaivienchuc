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

@WebServlet(name = "ThucHienServlet", value = "/ThucHienServlet")
public class ThucHienServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        VienChuc vc = (VienChuc) session.getAttribute("acc");
        if(vc == null) { response.sendRedirect("login.jsp"); return; }

        // Bổ sung lấy năm học (nếu chưa có thì mặc định)
        String namhoc = request.getParameter("namhoc");
        if (namhoc == null || namhoc.isEmpty()) {
            namhoc = "2026-2027/HK1";
        }

        // Đã sửa: Truyền đủ 2 tham số msvc và namhoc vào DAO
        KeHoachDAO dao = new KeHoachDAO();
        List<ChiTietKeHoach> list = dao.getDanhSachCongViec(vc.getMsvc(), namhoc);

        request.setAttribute("listThucHien", list);
        request.setAttribute("selectedNamHoc", namhoc); // Truyền xuống giao diện
        request.getRequestDispatcher("thuchien.jsp").forward(request, response);
    }
}